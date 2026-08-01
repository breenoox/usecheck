package br.com.usecheck.closings.core.domain;

import br.com.usecheck.closings.core.dto.output.OutputClosingTemplateSummaryDTO;

import java.util.Objects;

public class ClosingTemplate {
    private final Long id;
    private final Long organizationId;
    private final String name;
    private final boolean active;

    private ClosingTemplate(Long id, Long organizationId, String name, boolean active) {
        this.id = id;
        this.organizationId = Objects.requireNonNull(organizationId, "Organization ID cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.active = active;
    }

    public static ClosingTemplate newTemplate(Long organizationId, String name) {
        return new ClosingTemplate(null, organizationId, name, true);
    }

    public static ClosingTemplate toRestore(Long id, Long organizationId, String name, boolean active) {
        return new ClosingTemplate(id, organizationId, name, active);
    }

    public static OutputClosingTemplateSummaryDTO toOutputSummary(ClosingTemplate closingTemplate) {
        return new OutputClosingTemplateSummaryDTO(closingTemplate.id, closingTemplate.name);
    }

    public Long getId() {
        return id;
    }

    public Long getOrganizationId() {
        return organizationId;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }
}
