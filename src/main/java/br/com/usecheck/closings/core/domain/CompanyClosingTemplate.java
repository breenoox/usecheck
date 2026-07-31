package br.com.usecheck.closings.core.domain;

import java.util.Objects;

/**
 * Owned by the closings bounded context: records which ClosingTemplate a
 * given company (an entity of the external Company module) currently
 * follows. Modeled here - instead of as a field on Company/CompanyEntity -
 * so the closing engine's configuration never requires changes to the
 * Company module.
 */
public class CompanyClosingTemplate {
    private final Long id;
    private final Long companyId;
    private final Long closingTemplateId;

    private CompanyClosingTemplate(Long id, Long companyId, Long closingTemplateId) {
        this.id = id;
        this.companyId = Objects.requireNonNull(companyId, "Company ID cannot be null");
        this.closingTemplateId = Objects.requireNonNull(closingTemplateId, "Closing template ID cannot be null");
    }

    public static CompanyClosingTemplate assign(Long companyId, Long closingTemplateId) {
        return new CompanyClosingTemplate(null, companyId, closingTemplateId);
    }

    public static CompanyClosingTemplate toRestore(Long id, Long companyId, Long closingTemplateId) {
        return new CompanyClosingTemplate(id, companyId, closingTemplateId);
    }

    public Long getId() {
        return id;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public Long getClosingTemplateId() {
        return closingTemplateId;
    }
}
