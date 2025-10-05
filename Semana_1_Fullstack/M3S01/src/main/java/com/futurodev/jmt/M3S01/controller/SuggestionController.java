package com.futurodev.jmt.M3S01.controller;

import com.futurodev.jmt.M3S01.dto.*;
import com.futurodev.jmt.M3S01.service.SuggestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/suggestions")
public class SuggestionController {

    private final SuggestionService suggestionService;

    @PostMapping
    public ResponseEntity<SuggestionResponseDTO> create(@RequestBody SuggestionRequestDTO dto) {
        return new ResponseEntity<>(suggestionService.create(dto), HttpStatus.CREATED);
    }

    @PostMapping("/{id}/comments")
    public ResponseEntity<CommentResponseDTO> addComment(@PathVariable Long id,
                                                         @RequestBody CommentRequestDTO dto) {
        return new ResponseEntity<>(suggestionService.addComment(id, dto), HttpStatus.CREATED);
    }


    @GetMapping
    public ResponseEntity<List<SuggestionResponseDTO>> getAll(@RequestParam(required = false) String title) {
        return ResponseEntity.ok(suggestionService.getAll(title));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SuggestionResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(suggestionService.getById(id));
    }

    @GetMapping("/{id}/comments")
    public ResponseEntity<SuggestionWithCommentsResponseDTO> getByIdWithComments(@PathVariable Long id) {
        return ResponseEntity.ok(suggestionService.getByIdWithComments(id));
    }


    @PutMapping("/{id}")
    public ResponseEntity<SuggestionResponseDTO> update(@PathVariable Long id, @RequestBody SuggestionRequestDTO dto) {
        return ResponseEntity.ok(suggestionService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        suggestionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

