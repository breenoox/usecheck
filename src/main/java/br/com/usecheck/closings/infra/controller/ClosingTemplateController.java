package br.com.usecheck.closings.infra.controller;

import br.com.usecheck.closings.core.dto.ClosingTemplateStepWithObligationDTO;
import br.com.usecheck.closings.core.dto.input.AddClosingTemplateStepDTO;
import br.com.usecheck.closings.core.dto.input.CreateClosingTemplateDTO;
import br.com.usecheck.closings.core.dto.output.OutputClosingTemplateDTO;
import br.com.usecheck.closings.core.dto.output.OutputClosingTemplateSummaryDTO;
import br.com.usecheck.closings.core.usecase.AddClosingTemplateStepUseCase;
import br.com.usecheck.closings.core.usecase.CreateClosingTemplateUseCase;
import br.com.usecheck.closings.core.usecase.ListClosingTemplateStepsUseCase;
import br.com.usecheck.closings.core.usecase.ListClosingTemplatesUseCase;
import br.com.usecheck.common.dto.PaginatedResponseDTO;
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

import java.util.List;

@RestController
@RequestMapping("/api/v1/closing-templates")
@Tag(name = "Closing Templates", description = "Endpoints for configuring an organization's closing templates and their mandatory steps")
public class ClosingTemplateController {

    private final CreateClosingTemplateUseCase createClosingTemplateUseCase;
    private final AddClosingTemplateStepUseCase addClosingTemplateStepUseCase;
    private final ListClosingTemplateStepsUseCase listClosingTemplateStepsUseCase;
    private final ListClosingTemplatesUseCase listClosingTemplatesUseCase;

    public ClosingTemplateController(
            CreateClosingTemplateUseCase createClosingTemplateUseCase,
            AddClosingTemplateStepUseCase addClosingTemplateStepUseCase,
            ListClosingTemplateStepsUseCase listClosingTemplateStepsUseCase,
            ListClosingTemplatesUseCase listClosingTemplatesUseCase
    ) {
        this.createClosingTemplateUseCase = createClosingTemplateUseCase;
        this.addClosingTemplateStepUseCase = addClosingTemplateStepUseCase;
        this.listClosingTemplateStepsUseCase = listClosingTemplateStepsUseCase;
        this.listClosingTemplatesUseCase = listClosingTemplatesUseCase;
    }

    @PostMapping
    @Operation(
            summary = "Create a new closing template",
            description = "Creates a new closing template (gabarito) for an organization, active by default."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Closing template created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputClosingTemplateDTO.class)))
    })
    public ResponseEntity<OutputClosingTemplateDTO> create(@RequestBody CreateClosingTemplateDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(createClosingTemplateUseCase.execute(dto));
    }

    @PostMapping("/{id}/steps")
    @Operation(
            summary = "Add a mandatory step to a closing template",
            description = "Adds a recurring step, referencing a tax obligation from the catalog, that will be " +
                    "generated for every closing created from this template."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Step added successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClosingTemplateStepWithObligationDTO.class))),
            @ApiResponse(responseCode = "404", description = "Closing template or tax obligation not found")
    })
    public ResponseEntity<ClosingTemplateStepWithObligationDTO> addStep(
            @PathVariable
            @Parameter(description = "Closing template ID", required = true)
            Long id,
            @RequestBody AddClosingTemplateStepDTO dto
    ) {
        var step = addClosingTemplateStepUseCase.execute(id, dto.taxObligationId(), dto.priority());
        return ResponseEntity.status(HttpStatus.CREATED).body(step);
    }

    @GetMapping("/{id}/steps")
    @Operation(
            summary = "List the mandatory steps of a closing template",
            description = "Returns every recurring step configured for this closing template, ordered by priority."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Steps retrieved successfully")
    })
    public ResponseEntity<List<ClosingTemplateStepWithObligationDTO>> listSteps(
            @PathVariable
            @Parameter(description = "Closing template ID", required = true)
            Long id
    ) {
        return ResponseEntity.ok(listClosingTemplateStepsUseCase.execute(id));
    }

    @GetMapping
    @Operation(
            summary = "List all closing templates",
            description = "Returns a list of all closing templates, paginated."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Templates retrieved successfully")
    })
    public ResponseEntity<PaginatedResponseDTO<OutputClosingTemplateSummaryDTO>> listAll(
            @RequestParam(defaultValue = "0")
            @Parameter(description = "Page number (0-indexed)")
            int page,
            @RequestParam(defaultValue = "10")
            @Parameter(description = "Page size")
            int size
    ) {
        return ResponseEntity.ok(listClosingTemplatesUseCase.execute(page, size));
    }
}
