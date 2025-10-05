package com.futurodev.jmt.M3S01.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class SuggestionWithCommentsResponseDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime sentAt;
    private LocalDateTime updatedAt;
    private List<CommentResponseDTO> comments;
}
