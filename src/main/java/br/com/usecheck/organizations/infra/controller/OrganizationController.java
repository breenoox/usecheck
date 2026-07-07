package br.com.usecheck.organizations.infra.controller;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.organizations.core.dto.input.CreateOrganizationDTO;
import br.com.usecheck.organizations.core.dto.input.UpdateOrganizationDTO;
import br.com.usecheck.organizations.core.dto.output.OutputOrganizationDTO;
import br.com.usecheck.organizations.core.usecase.*;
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
@RequestMapping("/api/v1/organizations")
@Tag(name = "Organizations", description = "Endpoints for organization management")
public class OrganizationController {

    private final CreateOrganizationUseCase createOrganizationUseCase;
    private final UpdateOrganizationUseCase updateOrganizationUseCase;
    private final ListOrganizationByIdUseCase listOrganizationByIdUseCase;
    private final ListOrganizationsUseCase listOrganizationsUseCase;
    private final DeleteOrganizationUseCase deleteOrganizationUseCase;

    public OrganizationController(
            CreateOrganizationUseCase createOrganizationUseCase,
            UpdateOrganizationUseCase updateOrganizationUseCase,
            ListOrganizationByIdUseCase listOrganizationByIdUseCase,
            ListOrganizationsUseCase listOrganizationsUseCase,
            DeleteOrganizationUseCase deleteOrganizationUseCase
    ) {
        this.createOrganizationUseCase = createOrganizationUseCase;
        this.updateOrganizationUseCase = updateOrganizationUseCase;
        this.listOrganizationByIdUseCase = listOrganizationByIdUseCase;
        this.listOrganizationsUseCase = listOrganizationsUseCase;
        this.deleteOrganizationUseCase = deleteOrganizationUseCase;
    }

    @PostMapping
    @Operation(
            summary = "Create a new organization",
            description = "Creates a new organization with the provided information"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Organization created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputOrganizationDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<OutputOrganizationDTO> create(@RequestBody CreateOrganizationDTO dto) {
        OutputOrganizationDTO organization = createOrganizationUseCase.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(organization);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing organization",
            description = "Updates the organization information with the provided ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Organization updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputOrganizationDTO.class))),
            @ApiResponse(responseCode = "404", description = "Organization not found"),
            @ApiResponse(responseCode = "400", description = "Invalid input data")
    })
    public ResponseEntity<OutputOrganizationDTO> update(
            @PathVariable
            @Parameter(description = "Organization ID", required = true)
            Long id,
            @RequestBody UpdateOrganizationDTO dto
    ) {
        OutputOrganizationDTO organization = updateOrganizationUseCase.execute(id, dto);
        return ResponseEntity.ok(organization);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get organization by ID",
            description = "Retrieves an organization by their ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Organization found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputOrganizationDTO.class))),
            @ApiResponse(responseCode = "404", description = "Organization not found")
    })
    public ResponseEntity<OutputOrganizationDTO> getById(
            @PathVariable
            @Parameter(description = "Organization ID", required = true)
            Long id
    ) {
        OutputOrganizationDTO organization = listOrganizationByIdUseCase.execute(id);
        return ResponseEntity.ok(organization);
    }

    @GetMapping
    @Operation(
            summary = "List all organizations",
            description = "Retrieves a paginated list of all organizations"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Organizations retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseDTO.class)))
    })
    public ResponseEntity<PaginatedResponseDTO<OutputOrganizationDTO>> listAll(
            @RequestParam(defaultValue = "0")
            @Parameter(description = "Page number (0-indexed)")
            int start,
            @RequestParam(defaultValue = "10")
            @Parameter(description = "Page size")
            int limit
    ) {
        PaginatedResponseDTO<OutputOrganizationDTO> organizations = listOrganizationsUseCase.execute(start, limit);
        return ResponseEntity.ok(organizations);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete an organization",
            description = "Deletes the organization with the provided ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Organization deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Organization not found")
    })
    public ResponseEntity<Void> delete(
            @PathVariable
            @Parameter(description = "Organization ID", required = true)
            Long id
    ) {
        deleteOrganizationUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}
