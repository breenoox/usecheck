package br.com.usecheck.closings.infra.controller;

import br.com.usecheck.closings.core.dto.input.AddExtraClosingStepDTO;
import br.com.usecheck.closings.core.dto.output.ClosingDetailsOutputDTO;
import br.com.usecheck.closings.core.dto.output.ClosingStepOutputDTO;
import br.com.usecheck.closings.core.usecase.AddExtraClosingStepUseCase;
import br.com.usecheck.closings.core.usecase.GetClosingDetailsUseCase;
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
@RequestMapping("/api/v1")
@Tag(name = "Closings", description = "Endpoints for a company's monthly closing and its checklist of steps")
public class ClosingController {

    private final GetClosingDetailsUseCase getClosingDetailsUseCase;
    private final AddExtraClosingStepUseCase addExtraClosingStepUseCase;

    public ClosingController(
            GetClosingDetailsUseCase getClosingDetailsUseCase,
            AddExtraClosingStepUseCase addExtraClosingStepUseCase
    ) {
        this.getClosingDetailsUseCase = getClosingDetailsUseCase;
        this.addExtraClosingStepUseCase = addExtraClosingStepUseCase;
    }

    @GetMapping("/companies/{companyId}/closings")
    @Operation(
            summary = "Get a company's closing checklist for a reference month",
            description = "Returns the closing and every step (mandatory and one-off) for the given company and reference month (format MM/yyyy)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Closing found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClosingDetailsOutputDTO.class))),
            @ApiResponse(responseCode = "404", description = "Closing not found for this company/reference month")
    })
    public ResponseEntity<ClosingDetailsOutputDTO> getDetails(
            @PathVariable Long companyId,
            @RequestParam String referenceMonth
    ) {
        return ResponseEntity.ok(getClosingDetailsUseCase.execute(companyId, referenceMonth));
    }

    @PostMapping("/closings/{closingId}/steps")
    @Operation(
            summary = "Add a one-off step to a closing",
            description = "Adds a step that only applies to this specific closing (e.g. an obligation that isn't " +
                    "part of the company's recurring closing template for this month)."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Step added successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClosingStepOutputDTO.class))),
            @ApiResponse(responseCode = "404", description = "Closing or tax obligation not found"),
            @ApiResponse(responseCode = "409", description = "Closing is already completed")
    })
    public ResponseEntity<ClosingStepOutputDTO> addExtraStep(
            @PathVariable
            @Parameter(description = "Closing ID", required = true)
            Long closingId,
            @RequestBody AddExtraClosingStepDTO dto
    ) {
        var newStep = addExtraClosingStepUseCase.execute(closingId, dto.taxObligationId());
        return ResponseEntity.status(HttpStatus.CREATED).body(newStep.toOutput());
    }
}
