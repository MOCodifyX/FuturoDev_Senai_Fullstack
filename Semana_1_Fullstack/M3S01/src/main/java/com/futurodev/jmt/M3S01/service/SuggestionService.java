package com.futurodev.jmt.M3S01.service;

import com.futurodev.jmt.M3S01.dto.*;

import java.util.List;

public interface SuggestionService {

    SuggestionResponseDTO create(SuggestionRequestDTO dto);

    List<SuggestionResponseDTO> getAll(String titleFilter);

    SuggestionResponseDTO getById(Long id);

    SuggestionResponseDTO update(Long id, SuggestionRequestDTO dto);

    void delete(Long id);

    SuggestionWithCommentsResponseDTO getByIdWithComments(Long id);

    CommentResponseDTO addComment(Long suggestionId, CommentRequestDTO dto);

}
