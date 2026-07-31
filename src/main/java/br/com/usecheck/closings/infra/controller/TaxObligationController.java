package br.com.usecheck.closings.infra.controller;

import br.com.usecheck.closings.core.dto.output.OutputTaxObligationDTO;
import br.com.usecheck.closings.core.usecase.ListTaxObligationsUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tax-obligations")
@Tag(name = "Tax Obligations", description = "Endpoints for the global tax obligation catalog")
public class TaxObligationController {

    private final ListTaxObligationsUseCase listTaxObligationsUseCase;

    public TaxObligationController(ListTaxObligationsUseCase listTaxObligationsUseCase) {
        this.listTaxObligationsUseCase = listTaxObligationsUseCase;
    }

    @GetMapping
    @Operation(
            summary = "List the tax obligation catalog",
            description = "Returns every tax obligation available to be used when configuring closing template steps or one-off closing steps."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tax obligations retrieved successfully")
    })
    public ResponseEntity<List<OutputTaxObligationDTO>> listAll() {
        return ResponseEntity.ok(listTaxObligationsUseCase.execute());
    }
}
