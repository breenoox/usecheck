package br.com.usecheck.closings.infra.controller;

import br.com.usecheck.closings.core.dto.output.ClosingStepOutputDTO;
import br.com.usecheck.closings.core.usecase.CompleteClosingStepUseCase;
import br.com.usecheck.users.core.gateway.IUserGateway;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/closing-steps")
@Tag(name = "Closing Steps", description = "Endpoints for checking off delivered tax obligations")
public class ClosingStepController {

    private final CompleteClosingStepUseCase completeClosingStepUseCase;
    private final IUserGateway userGateway;

    public ClosingStepController(
            CompleteClosingStepUseCase completeClosingStepUseCase,
            IUserGateway userGateway
    ) {
        this.completeClosingStepUseCase = completeClosingStepUseCase;
        this.userGateway = userGateway;
    }

    @PatchMapping("/{id}/complete")
    @Operation(
            summary = "Mark a closing step as delivered",
            description = "Marks the tax obligation for this step as delivered by the currently authenticated user. " +
                    "Safe under concurrent requests: multiple users can check off different steps of the same " +
                    "closing at the same time without losing the parent closing's status update."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Step completed successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = ClosingStepOutputDTO.class))),
            @ApiResponse(responseCode = "404", description = "Closing step not found")
    })
    public ResponseEntity<ClosingStepOutputDTO> complete(
            @PathVariable
            @Parameter(description = "Closing step ID", required = true)
            Long id,
            Authentication authentication
    ) {
        Long completedByUserId = resolveCurrentUserId(authentication);
        var completedStep = completeClosingStepUseCase.execute(id, completedByUserId);
        return ResponseEntity.ok(completedStep.toOutput());
    }

    private Long resolveCurrentUserId(Authentication authentication) {
        return userGateway.findUserByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalStateException("Authenticated user not found: " + authentication.getName()))
                .getId();
    }
}
