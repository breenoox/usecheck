package br.com.usecheck.closings.infra.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "closing_steps", indexes = @Index(name = "idx_closing_steps_closing_id", columnList = "closing_id"))
public class ClosingStepEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "closing_id", nullable = false, foreignKey = @ForeignKey(name = "fk_closing_steps_closing"))
    private ClosingEntity closing;

    @Column(name = "tax_obligation_id", nullable = false)
    private Long taxObligationId;

    @Column(name = "obligation_name_snapshot", nullable = false, length = 150)
    private String obligationNameSnapshot;

    @Column(name = "mandatory", nullable = false)
    private boolean mandatory;

    @Column(name = "completed", nullable = false)
    private boolean completed;

    @Column(name = "completion_date")
    private LocalDateTime completionDate;

    @Column(name = "completed_by_user_id")
    private Long completedByUserId;

    public ClosingStepEntity(
            Long id,
            ClosingEntity closing,
            Long taxObligationId,
            String obligationNameSnapshot,
            boolean mandatory,
            boolean completed,
            LocalDateTime completionDate,
            Long completedByUserId
    ) {
        this.id = id;
        this.closing = closing;
        this.taxObligationId = taxObligationId;
        this.obligationNameSnapshot = obligationNameSnapshot;
        this.mandatory = mandatory;
        this.completed = completed;
        this.completionDate = completionDate;
        this.completedByUserId = completedByUserId;
    }
}
