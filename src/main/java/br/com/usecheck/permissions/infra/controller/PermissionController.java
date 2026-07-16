package br.com.usecheck.permissions.infra.controller;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.permissions.core.dto.output.OutputPermissionDTO;
import br.com.usecheck.permissions.core.usecase.GetAllPermissionsUseCase;
import br.com.usecheck.permissions.core.usecase.GetPermissionByIdUseCase;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/permissions")
@Tag(name = "Permissions", description = "Endpoints for users permissions")
public class PermissionController {

    private final GetAllPermissionsUseCase getAllPermissionsUseCase;
    private final GetPermissionByIdUseCase getPermissionByIdUseCase;

    public PermissionController(
            GetAllPermissionsUseCase getAllPermissionsUseCase,
            GetPermissionByIdUseCase getPermissionByIdUseCase
    ) {
        this.getAllPermissionsUseCase = getAllPermissionsUseCase;
        this.getPermissionByIdUseCase = getPermissionByIdUseCase;
    }

    @GetMapping
    public ResponseEntity<PaginatedResponseDTO<OutputPermissionDTO>> getAllPermissions() {
        PaginatedResponseDTO<OutputPermissionDTO> permissions = getAllPermissionsUseCase.execute();
        return ResponseEntity.ok(permissions);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OutputPermissionDTO> getPermissionById(
        @PathVariable Long id
    ) {
        OutputPermissionDTO permission = getPermissionByIdUseCase.execute(id);
        return ResponseEntity.ok(permission);
    }
}