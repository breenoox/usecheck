package br.com.usecheck.companies.infra.entity;

import br.com.usecheck.organizations.infra.entity.OrganizationEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@Table(name = "companies")
public class CompanyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "organization_id", nullable = false, foreignKey = @ForeignKey(name = "fk_companies_organization"))
    private OrganizationEntity organization;

    @Column(name="business_name", nullable = false, length = 150)
    private String business_name;

    @Column(name="company_name", nullable = false, length = 150)
    private String company_name;

    @Column(name="cnpj", nullable = false, unique = true, length = 18)
    private String cnpj;

    @Column(name="active", nullable = false)
    private boolean active;

    @Column(name="created_at")
    private LocalDateTime created_at;

    @Column(name="updated_at")
    private LocalDateTime updated_at;

    public CompanyEntity(Long id, OrganizationEntity organization, String business_name, String company_name, String cnpj, boolean active, LocalDateTime created_at, LocalDateTime updated_at) {
        this.id = id;
        this.organization = organization;
        this.business_name = business_name;
        this.company_name = company_name;
        this.cnpj = cnpj;
        this.active = active;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }
}

