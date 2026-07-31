package br.com.usecheck.closings.core.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;

public record AddClosingTemplateStepDTO(
        @Schema(description = "Tax obligation ID this step refers to", example = "1")
        Long taxObligationId,
        @Schema(description = "Execution priority/order within the template", example = "1")
        int priority
) {
}
