package br.com.usecheck.closings.core.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;

public record AssignClosingTemplateDTO(
        @Schema(description = "Closing template ID this company should follow", example = "1")
        Long closingTemplateId
) {
}
