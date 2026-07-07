package br.com.usecheck.companies.infra.controller;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.companies.core.dto.input.CreateCompanyDTO;
import br.com.usecheck.companies.core.dto.input.UpdateCompanyDTO;
import br.com.usecheck.companies.core.dto.output.OutputCompanyDTO;
import br.com.usecheck.companies.core.usecase.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/companies")
@Tag(name = "Companies", description = "Endpoints for company management")
public class CompanyController {

    private final CreateCompanyUseCase createCompanyUseCase;
    private final UpdateCompanyUseCase updateCompanyUseCase;
    private final ListCompanyByIdUseCase listCompanyByIdUseCase;
    private final ListCompaniesUseCase listCompaniesUseCase;
    private final DeleteCompanyUseCase deleteCompanyUseCase;

    public CompanyController(
            CreateCompanyUseCase createCompanyUseCase,
            UpdateCompanyUseCase updateCompanyUseCase,
            ListCompanyByIdUseCase listCompanyByIdUseCase,
            ListCompaniesUseCase listCompaniesUseCase,
            DeleteCompanyUseCase deleteCompanyUseCase
    ) {
        this.createCompanyUseCase = createCompanyUseCase;
        this.updateCompanyUseCase = updateCompanyUseCase;
        this.listCompanyByIdUseCase = listCompanyByIdUseCase;
        this.listCompaniesUseCase = listCompaniesUseCase;
        this.deleteCompanyUseCase = deleteCompanyUseCase;
    }

    @PostMapping
    @Operation(
            summary = "Create a new company",
            description = "Creates a new company with the provided information. The organization must exist."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Company created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputCompanyDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "404", description = "Organization not found"),
            @ApiResponse(responseCode = "409", description = "Company already exists with this CNPJ")
    })
    public ResponseEntity<OutputCompanyDTO> create(@RequestBody CreateCompanyDTO dto) {
        OutputCompanyDTO company = createCompanyUseCase.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(company);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing company",
            description = "Updates the company information with the provided ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Company updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputCompanyDTO.class))),
            @ApiResponse(responseCode = "404", description = "Company not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<OutputCompanyDTO> update(
            @PathVariable
            @Parameter(description = "Company ID", required = true)
            Long id,
            @RequestBody UpdateCompanyDTO dto
    ) {
        OutputCompanyDTO company = updateCompanyUseCase.execute(id, dto);
        return ResponseEntity.ok(company);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get company by ID",
            description = "Retrieves a company by their ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Company found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputCompanyDTO.class))),
            @ApiResponse(responseCode = "404", description = "Company not found")
    })
    public ResponseEntity<OutputCompanyDTO> getById(
            @PathVariable
            @Parameter(description = "Company ID", required = true)
            Long id
    ) {
        OutputCompanyDTO company = listCompanyByIdUseCase.execute(id);
        return ResponseEntity.ok(company);
    }

    @GetMapping
    @Operation(
            summary = "List all companies",
            description = "Retrieves a paginated list of all companies"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Companies retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseDTO.class)))
    })
    public ResponseEntity<PaginatedResponseDTO<OutputCompanyDTO>> listAll(
            @RequestParam(defaultValue = "0")
            @Parameter(description = "Page number (0-indexed)")
            int start,
            @RequestParam(defaultValue = "10")
            @Parameter(description = "Page size")
            int limit
    ) {
        PaginatedResponseDTO<OutputCompanyDTO> companies = listCompaniesUseCase.execute(start, limit);
        return ResponseEntity.ok(companies);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a company",
            description = "Deletes the company with the provided ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Company deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Company not found")
    })
    public ResponseEntity<Void> delete(
            @PathVariable
            @Parameter(description = "Company ID", required = true)
            Long id
    ) {
        deleteCompanyUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
