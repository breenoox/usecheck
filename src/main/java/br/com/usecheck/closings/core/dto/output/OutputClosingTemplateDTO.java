package br.com.usecheck.closings.core.dto.output;

import io.swagger.v3.oas.annotations.media.Schema;

public record OutputClosingTemplateDTO(
        @Schema(description = "Closing template's unique identifier", example = "1")
        Long id,
        @Schema(description = "Organization ID this closing template belongs to", example = "1")
        Long organizationId,
        @Schema(description = "Closing template's name", example = "Fechamento Padrao PJ")
        String name,
        @Schema(description = "Closing template's status", example = "true")
        boolean active
) {
}
