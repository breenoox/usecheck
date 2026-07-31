package br.com.usecheck.closings.infra.controller;

import br.com.usecheck.closings.core.dto.CompanyClosingTemplateDTO;
import br.com.usecheck.closings.core.dto.input.AssignClosingTemplateDTO;
import br.com.usecheck.closings.core.usecase.AssignClosingTemplateToCompanyUseCase;
import br.com.usecheck.closings.core.usecase.GetCompanyClosingTemplateUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/companies/{companyId}/closing-template")
@Tag(name = "Company Closing Template", description = "Endpoints for assigning which closing template a specific company follows")
public class CompanyClosingTemplateController {

    private final AssignClosingTemplateToCompanyUseCase assignClosingTemplateToCompanyUseCase;
    private final GetCompanyClosingTemplateUseCase getCompanyClosingTemplateUseCase;

    public CompanyClosingTemplateController(
            AssignClosingTemplateToCompanyUseCase assignClosingTemplateToCompanyUseCase,
            GetCompanyClosingTemplateUseCase getCompanyClosingTemplateUseCase
    ) {
        this.assignClosingTemplateToCompanyUseCase = assignClosingTemplateToCompanyUseCase;
        this.getCompanyClosingTemplateUseCase = getCompanyClosingTemplateUseCase;
    }

    @PutMapping
    @Operation(
            summary = "Assign a closing template to a company",
            description = "Sets (or replaces) which closing template this company follows for future monthly closings."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Assignment saved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CompanyClosingTemplateDTO.class))),
            @ApiResponse(responseCode = "404", description = "Company or closing template not found")
    })
    public ResponseEntity<CompanyClosingTemplateDTO> assign(
            @PathVariable
            @Parameter(description = "Company ID", required = true)
            Long companyId,
            @RequestBody AssignClosingTemplateDTO dto
    ) {
        return ResponseEntity.ok(assignClosingTemplateToCompanyUseCase.execute(companyId, dto.closingTemplateId()));
    }

    @GetMapping
    @Operation(
            summary = "Get the closing template a company currently follows",
            description = "Returns 204 No Content when the company has no closing template configured yet."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Assignment found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = CompanyClosingTemplateDTO.class))),
            @ApiResponse(responseCode = "204", description = "No closing template configured for this company")
    })
    public ResponseEntity<CompanyClosingTemplateDTO> get(
            @PathVariable
            @Parameter(description = "Company ID", required = true)
            Long companyId
    ) {
        return getCompanyClosingTemplateUseCase.execute(companyId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.noContent().build());
    }
}
