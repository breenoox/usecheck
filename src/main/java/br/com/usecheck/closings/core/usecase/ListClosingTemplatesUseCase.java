package br.com.usecheck.closings.core.usecase;

import br.com.usecheck.closings.core.domain.ClosingTemplate;
import br.com.usecheck.closings.core.dto.output.OutputClosingTemplateSummaryDTO;
import br.com.usecheck.closings.core.gateway.IClosingTemplateGateway;
import br.com.usecheck.common.dto.PaginatedResponseDTO;

import java.util.List;

public class ListClosingTemplatesUseCase {

    private final IClosingTemplateGateway closingTemplateGateway;

    public ListClosingTemplatesUseCase(
            IClosingTemplateGateway closingTemplateGateway
    ) {
        this.closingTemplateGateway  = closingTemplateGateway;
    }

    public PaginatedResponseDTO<OutputClosingTemplateSummaryDTO> execute(int page, int size) {
        PaginatedResponseDTO<ClosingTemplate> templates = this.closingTemplateGateway.findAll(page, size);

        List<OutputClosingTemplateSummaryDTO> outputTemplates = templates
                .items()
                .stream()
                .map(ClosingTemplate::toOutputSummary)
                .toList();

        return new PaginatedResponseDTO<OutputClosingTemplateSummaryDTO>(
                outputTemplates,
                templates.totalItems(),
                templates.totalPages(),
                templates.currentPage(),
                templates.pageSize()
        );
    }
}