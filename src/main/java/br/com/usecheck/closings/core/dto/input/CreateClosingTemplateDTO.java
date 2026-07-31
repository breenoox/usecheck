package br.com.usecheck.closings.core.dto.input;

import io.swagger.v3.oas.annotations.media.Schema;

public record CreateClosingTemplateDTO(
        @Schema(description = "Organization ID this closing template belongs to", example = "1")
        Long organizationId,
        @Schema(description = "Closing template's name", example = "Fechamento Padrao PJ")
        String name
) {
}
