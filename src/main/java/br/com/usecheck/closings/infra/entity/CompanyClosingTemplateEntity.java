package br.com.usecheck.closings.infra.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
@Table(
        name = "company_closing_templates",
        uniqueConstraints = @UniqueConstraint(name = "uk_company_closing_templates_company", columnNames = "company_id")
)
public class CompanyClosingTemplateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "company_id", nullable = false)
    private Long companyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "closing_template_id", nullable = false, foreignKey = @ForeignKey(name = "fk_company_closing_templates_template"))
    private ClosingTemplateEntity closingTemplate;

    public CompanyClosingTemplateEntity(Long id, Long companyId, ClosingTemplateEntity closingTemplate) {
        this.id = id;
        this.companyId = companyId;
        this.closingTemplate = closingTemplate;
    }
}
