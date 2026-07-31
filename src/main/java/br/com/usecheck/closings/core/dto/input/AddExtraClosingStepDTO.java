package br.com.usecheck.closings.core.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;

public record AddExtraClosingStepDTO(
        @Schema(description = "Tax obligation ID for this one-off step", example = "1")
        Long taxObligationId
) {
}
