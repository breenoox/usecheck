package br.com.usecheck.closings.core.dto.output;

import io.swagger.v3.oas.annotations.media.Schema;

public record OutputClosingTemplateSummaryDTO(
        @Schema(description = "Organization ID this closing template belongs to", example = "1")
        Long id,
        @Schema(description = "Closing template's name", example = "Fechamento Padrao PJ")
        String name
) { }