package com.futurodev.jmt.M3S01.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CommentResponseDTO {
    private Long id;
    private Long suggestionId;
    private String text;
    private LocalDateTime sentAt;
}

