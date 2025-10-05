package com.futurodev.jmt.M3S01.service;

import com.futurodev.jmt.M3S01.dto.*;
import com.futurodev.jmt.M3S01.entity.CommentEntity;
import com.futurodev.jmt.M3S01.entity.SuggestionEntity;
import com.futurodev.jmt.M3S01.repository.CommentRepository;
import com.futurodev.jmt.M3S01.repository.SuggestionRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SuggestionServiceImpl implements SuggestionService {

    private final SuggestionRepository suggestionRepository;
    private final CommentRepository commentRepository;

    @Override
    public SuggestionResponseDTO create(SuggestionRequestDTO dto) {
        SuggestionEntity entity = new SuggestionEntity();
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setSentAt(LocalDateTime.now());

        SuggestionEntity saved = suggestionRepository.save(entity);

        return SuggestionResponseDTO.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .description(saved.getDescription())
                .sentAt(saved.getSentAt())
                .updatedAt(saved.getUpdatedAt())
                .build();
    }

    @Override
    public List<SuggestionResponseDTO> getAll(String titleFilter) {
        List<SuggestionEntity> suggestions;

        if(titleFilter != null && !titleFilter.isEmpty()) {
            suggestions = suggestionRepository.findByTitleContainingIgnoreCaseOrderByUpdatedAtDesc(titleFilter);
        } else {
            suggestions = suggestionRepository.findAllByOrderByUpdatedAtDesc();
        }

        return suggestions.stream()
                .map(s -> SuggestionResponseDTO.builder()
                        .id(s.getId())
                        .title(s.getTitle())
                        .description(s.getDescription())
                        .sentAt(s.getSentAt())
                        .updatedAt(s.getUpdatedAt())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public SuggestionResponseDTO getById(Long id) {
        SuggestionEntity entity = suggestionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Suggestion with ID " + id + " not found"));
        return SuggestionResponseDTO.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .sentAt(entity.getSentAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    @Override
    public SuggestionResponseDTO update(Long id, SuggestionRequestDTO dto) {
        SuggestionEntity entity = suggestionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Suggestion with ID " + id + " not found"));
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setUpdatedAt(LocalDateTime.now());

        SuggestionEntity saved = suggestionRepository.save(entity);

        return SuggestionResponseDTO.builder()
                .id(saved.getId())
                .title(saved.getTitle())
                .description(saved.getDescription())
                .sentAt(saved.getSentAt())
                .updatedAt(saved.getUpdatedAt())
                .build();
    }

    @Override
    public void delete(Long id) {
        suggestionRepository.deleteById(id);
    }

    @Override
    public SuggestionWithCommentsResponseDTO getByIdWithComments(Long id) {
        SuggestionEntity suggestion = suggestionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Suggestion with ID " + id + " not found"));

        List<CommentResponseDTO> sortedComments = suggestion.getComments().stream()
                .sorted(Comparator.comparing(CommentEntity::getSentAt).reversed())
                .map(c -> CommentResponseDTO.builder()
                        .id(c.getId())
                        .suggestionId(c.getSuggestion().getId())
                        .text(c.getText())
                        .sentAt(c.getSentAt())
                        .build())
                .collect(Collectors.toList());

        return SuggestionWithCommentsResponseDTO.builder()
                .id(suggestion.getId())
                .title(suggestion.getTitle())
                .description(suggestion.getDescription())
                .sentAt(suggestion.getSentAt())
                .updatedAt(suggestion.getUpdatedAt())
                .comments(sortedComments)
                .build();
    }

    @Override
    public CommentResponseDTO addComment(Long suggestionId, CommentRequestDTO dto) {
        SuggestionEntity suggestion = suggestionRepository.findById(suggestionId)
                .orElseThrow(() -> new EntityNotFoundException("Suggestion with ID " + suggestionId + " not found"));

        CommentEntity comment = new CommentEntity();
        comment.setText(dto.getText());
        comment.setSuggestion(suggestion);
        comment.setSentAt(LocalDateTime.now());

        // Atualiza a data de atualização da sugestão
        suggestion.setUpdatedAt(LocalDateTime.now());

        suggestionRepository.save(suggestion); // salva atualização da sugestão
        comment = commentRepository.save(comment); // salva o comentário

        return CommentResponseDTO.builder()
                .id(comment.getId())
                .suggestionId(suggestion.getId())
                .text(comment.getText())
                .sentAt(comment.getSentAt())
                .build();
    }

}


