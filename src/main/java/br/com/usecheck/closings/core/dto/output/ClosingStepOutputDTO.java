package br.com.usecheck.closings.core.dto.output;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record ClosingStepOutputDTO(
        @Schema(description = "Closing step's unique identifier", example = "1")
        Long id,
        @Schema(description = "Closing ID this step belongs to", example = "1")
        Long closingId,
        @Schema(description = "Tax obligation ID this step refers to", example = "1")
        Long taxObligationId,
        @Schema(description = "Obligation name at the time this step was created (snapshot)", example = "DCTF")
        String obligationNameSnapshot,
        @Schema(description = "true for a recurring step generated from the closing template, false for a one-off step added to this specific closing", example = "true")
        boolean mandatory,
        @Schema(description = "Whether this step has been marked as delivered/completed", example = "false")
        boolean completed,
        @Schema(description = "When this step was completed", example = "2026-08-05T14:30:00")
        LocalDateTime completionDate,
        @Schema(description = "ID of the user who completed this step", example = "1")
        Long completedByUserId
) {
}
