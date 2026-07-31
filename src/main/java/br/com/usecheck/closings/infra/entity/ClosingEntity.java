package br.com.usecheck.closings.infra.entity;

import br.com.usecheck.closings.core.domain.ClosingStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(
        name = "closings",
        uniqueConstraints = @UniqueConstraint(name = "uk_closings_company_reference_month", columnNames = {"company_id", "reference_month"})
)
public class ClosingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "company_id", nullable = false)
    private Long companyId;

    @Column(name = "closing_template_id", nullable = false)
    private Long closingTemplateId;

    @Column(name = "reference_month", nullable = false, length = 7)
    private String referenceMonth;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private ClosingStatus status;

    public ClosingEntity(Long id, Long companyId, Long closingTemplateId, String referenceMonth, ClosingStatus status) {
        this.id = id;
        this.companyId = companyId;
        this.closingTemplateId = closingTemplateId;
        this.referenceMonth = referenceMonth;
        this.status = status;
    }
}
