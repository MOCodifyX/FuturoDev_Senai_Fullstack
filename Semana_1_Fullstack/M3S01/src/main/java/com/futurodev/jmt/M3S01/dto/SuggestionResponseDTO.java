package com.futurodev.jmt.M3S01.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class SuggestionResponseDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDateTime sentAt;
    private LocalDateTime updatedAt;
}



