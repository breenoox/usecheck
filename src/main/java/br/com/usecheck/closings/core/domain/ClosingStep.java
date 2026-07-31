package br.com.usecheck.closings.core.domain;

import br.com.usecheck.closings.core.dto.output.ClosingStepOutputDTO;

import java.time.LocalDateTime;
import java.util.Objects;

public class ClosingStep {
    private final Long id;
    private final Long closingId;
    private final Long taxObligationId;
    private final String obligationNameSnapshot;
    private final boolean mandatory;
    private boolean completed;
    private LocalDateTime completionDate;
    private Long completedByUserId;

    private ClosingStep(
            Long id,
            Long closingId,
            Long taxObligationId,
            String obligationNameSnapshot,
            boolean mandatory,
            boolean completed,
            LocalDateTime completionDate,
            Long completedByUserId
    ) {
        this.id = id;
        this.closingId = Objects.requireNonNull(closingId, "Closing ID cannot be null");
        this.taxObligationId = Objects.requireNonNull(taxObligationId, "Tax obligation ID cannot be null");
        this.obligationNameSnapshot = Objects.requireNonNull(obligationNameSnapshot, "Obligation name snapshot cannot be null");
        this.mandatory = mandatory;
        this.completed = completed;
        this.completionDate = completionDate;
        this.completedByUserId = completedByUserId;
    }

    /**
     * A recurring step generated from the company's closing template.
     */
    public static ClosingStep newMandatoryStep(Long closingId, Long taxObligationId, String obligationNameSnapshot) {
        return new ClosingStep(null, closingId, taxObligationId, obligationNameSnapshot, true, false, null, null);
    }

    /**
     * A one-off step added directly to a specific closing, not part of the
     * company's recurring closing template.
     */
    public static ClosingStep newExtraStep(Long closingId, Long taxObligationId, String obligationNameSnapshot) {
        return new ClosingStep(null, closingId, taxObligationId, obligationNameSnapshot, false, false, null, null);
    }

    public static ClosingStep toRestore(
            Long id,
            Long closingId,
            Long taxObligationId,
            String obligationNameSnapshot,
            boolean mandatory,
            boolean completed,
            LocalDateTime completionDate,
            Long completedByUserId
    ) {
        return new ClosingStep(id, closingId, taxObligationId, obligationNameSnapshot, mandatory, completed, completionDate, completedByUserId);
    }

    public void complete(Long completedByUserId) {
        if (this.completed) return;
        this.completed = true;
        this.completionDate = LocalDateTime.now();
        this.completedByUserId = Objects.requireNonNull(completedByUserId, "Completed by user ID cannot be null");
    }

    public ClosingStepOutputDTO toOutput() {
        return new ClosingStepOutputDTO(
                this.id,
                this.closingId,
                this.taxObligationId,
                this.obligationNameSnapshot,
                this.mandatory,
                this.completed,
                this.completionDate,
                this.completedByUserId
        );
    }

    public Long getId() {
        return id;
    }

    public Long getClosingId() {
        return closingId;
    }

    public Long getTaxObligationId() {
        return taxObligationId;
    }

    public String getObligationNameSnapshot() {
        return obligationNameSnapshot;
    }

    public boolean isMandatory() {
        return mandatory;
    }

    public boolean isCompleted() {
        return completed;
    }

    public LocalDateTime getCompletionDate() {
        return completionDate;
    }

    public Long getCompletedByUserId() {
        return completedByUserId;
    }
}
