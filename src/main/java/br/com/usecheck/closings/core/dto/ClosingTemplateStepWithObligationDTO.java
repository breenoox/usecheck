package br.com.usecheck.closings.core.dto;

public record ClosingTemplateStepWithObligationDTO(
        Long id,
        Long taxObligationId,
        String obligationName,
        int priority
) {
}
