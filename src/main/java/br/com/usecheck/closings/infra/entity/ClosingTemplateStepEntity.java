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

@Entity
@Getter
@NoArgsConstructor
@Table(name = "closing_template_steps", indexes = @Index(name = "idx_closing_template_steps_template_id", columnList = "closing_template_id"))
public class ClosingTemplateStepEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "closing_template_id", nullable = false, foreignKey = @ForeignKey(name = "fk_closing_template_steps_template"))
    private ClosingTemplateEntity closingTemplate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tax_obligation_id", nullable = false, foreignKey = @ForeignKey(name = "fk_closing_template_steps_obligation"))
    private TaxObligationEntity taxObligation;

    @Column(name = "priority", nullable = false)
    private int priority;

    public ClosingTemplateStepEntity(Long id, ClosingTemplateEntity closingTemplate, TaxObligationEntity taxObligation, int priority) {
        this.id = id;
        this.closingTemplate = closingTemplate;
        this.taxObligation = taxObligation;
        this.priority = priority;
    }
}
