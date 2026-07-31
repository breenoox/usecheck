package br.com.usecheck.closings.core.dto.output;

import br.com.usecheck.closings.core.domain.ClosingStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

public record ClosingDetailsOutputDTO(
        @Schema(description = "Closing's unique identifier", example = "1")
        Long id,
        @Schema(description = "Company ID this closing belongs to", example = "1")
        Long companyId,
        @Schema(description = "Closing template ID used to generate this closing", example = "1")
        Long closingTemplateId,
        @Schema(description = "Reference month, format MM/yyyy", example = "08/2026")
        String referenceMonth,
        @Schema(description = "Closing's current status")
        ClosingStatus status,
        List<ClosingStepOutputDTO> steps
) {
}
