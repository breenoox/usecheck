package br.com.usecheck.companies.core.domain;

import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.dto.CompanyPersistenceDTO;

import java.time.LocalDateTime;
import java.util.Objects;

public class Company {
    private Long id;
    private Long organization_id;
    private String business_name;
    private String company_name;
    private String cnpj;
    private boolean active;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    private Company(
            Long id,
            Long organization_id,
            String business_name,
            String company_name,
            String cnpj,
            boolean active,
            LocalDateTime created_at,
            LocalDateTime updated_at
    ) {
        this.id = id;
        this.organization_id = Objects.requireNonNull(organization_id, "Organization ID cannot be null");
        this.business_name = Objects.requireNonNull(business_name, "Business name cannot be null");
        this.company_name = Objects.requireNonNull(company_name, "Company name cannot be null");
        this.cnpj = Objects.requireNonNull(cnpj, "CNPJ cannot be null");
        this.active = active;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public static Company newCompany(
            Long organization_id,
            String business_name,
            String company_name,
            String cnpj
    ) {
        return new Company(
                null,
                organization_id,
                business_name,
                company_name,
                cnpj,
                true,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    public void updateCompany(
            String business_name,
            String company_name,
            String cnpj,
            boolean active
    ) {
        this.business_name = business_name;
        this.company_name = company_name;
        this.cnpj = cnpj;
        this.active = active;
        this.updated_at = LocalDateTime.now();
    }

    public OutputCompanyDTO toOutput() {
        return new OutputCompanyDTO(
                this.id,
                this.organization_id,
                this.business_name,
                this.company_name,
                this.cnpj,
                this.active,
                this.created_at
        );
    }

    public CompanyPersistenceDTO toPersistence() {
        return new CompanyPersistenceDTO(
                this.id,
                this.organization_id,
                this.business_name,
                this.company_name,
                this.cnpj,
                this.active,
                this.created_at,
                this.updated_at
        );
    }

    public static Company toRestore(
            Long id,
            Long organization_id,
            String business_name,
            String company_name,
            String cnpj,
            boolean active,
            LocalDateTime created_at,
            LocalDateTime updated_at
    ) {
        return new Company(
                id,
                organization_id,
                business_name,
                company_name,
                cnpj,
                active,
                created_at,
                updated_at
        );
    }

    public Long getId() {
        return id;
    }

    public Long getOrganizationId() {
        return organization_id;
    }

    public String getBusinessName() {
        return business_name;
    }

    public String getCompanyName() {
        return company_name;
    }

    public String getCnpj() {
        return cnpj;
    }

    public boolean isActive() {
        return active;
    }

    public LocalDateTime getCreatedAt() {
        return created_at;
    }

    public LocalDateTime getUpdatedAt() {
        return updated_at;
    }
}
