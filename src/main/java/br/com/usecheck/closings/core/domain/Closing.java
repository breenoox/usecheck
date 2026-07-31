package br.com.usecheck.closings.core.domain;

import java.util.Objects;

public class Closing {
    private final Long id;
    private final Long companyId;
    private final Long closingTemplateId;
    private final String referenceMonth;
    private ClosingStatus status;

    private Closing(Long id, Long companyId, Long closingTemplateId, String referenceMonth, ClosingStatus status) {
        this.id = id;
        this.companyId = Objects.requireNonNull(companyId, "Company ID cannot be null");
        this.closingTemplateId = Objects.requireNonNull(closingTemplateId, "Closing template ID cannot be null");
        this.referenceMonth = Objects.requireNonNull(referenceMonth, "Reference month cannot be null");
        this.status = Objects.requireNonNull(status, "Status cannot be null");
    }

    public static Closing newClosing(Long companyId, Long closingTemplateId, String referenceMonth) {
        return new Closing(null, companyId, closingTemplateId, referenceMonth, ClosingStatus.PENDING);
    }

    public static Closing toRestore(Long id, Long companyId, Long closingTemplateId, String referenceMonth, ClosingStatus status) {
        return new Closing(id, companyId, closingTemplateId, referenceMonth, status);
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

    public String getReferenceMonth() {
        return referenceMonth;
    }

    public ClosingStatus getStatus() {
        return status;
    }
}
