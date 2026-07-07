package br.com.usecheck.base.dto;

import java.time.LocalDateTime;

public record ErrorResponseDTO(
        int status,
        String code,
        String message,
        LocalDateTime dateTime
) { }
