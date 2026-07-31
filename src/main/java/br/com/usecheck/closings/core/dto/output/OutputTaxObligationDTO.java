package br.com.usecheck.closings.core.dto.output;

import br.com.usecheck.closings.core.domain.TaxObligationScope;
import io.swagger.v3.oas.annotations.media.Schema;

public record OutputTaxObligationDTO(
        @Schema(description = "Tax obligation's unique identifier", example = "1")
        Long id,
        @Schema(description = "Tax obligation's name", example = "DCTF")
        String name,
        @Schema(description = "Tax obligation's scope", example = "FEDERAL")
        TaxObligationScope scope
) {
}
