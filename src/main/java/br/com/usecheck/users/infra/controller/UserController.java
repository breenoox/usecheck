package br.com.usecheck.users.infra.controller;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.users.core.dto.input.CreateUserDTO;
import br.com.usecheck.users.core.dto.input.UpdateUserDTO;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.usecase.*;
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
@RequestMapping("/api/v1/users")
@Tag(name = "Users", description = "Endpoints for user management")
public class UserController {

    private final CreateUserUseCase createUserUseCase;
    private final UpdateUserUseCase updateUserUseCase;
    private final DeleteUserUseCase deleteUserUseCase;
    private final ListUsersUseCase listUsersUseCase;
    private final ListUserByIdUseCase listUserByIdUseCase;

    public UserController(
            CreateUserUseCase createUserUseCase,
            UpdateUserUseCase updateUserUseCase,
            DeleteUserUseCase deleteUserUseCase,
            ListUsersUseCase listUsersUseCase,
            ListUserByIdUseCase listUserByIdUseCase

    ) {
        this.createUserUseCase = createUserUseCase;
        this.updateUserUseCase = updateUserUseCase;
        this.deleteUserUseCase = deleteUserUseCase;
        this.listUsersUseCase = listUsersUseCase;
        this.listUserByIdUseCase = listUserByIdUseCase;
    }

    @PostMapping
    @Operation(
            summary = "Create a new user",
            description = "Creates a new user with the provided information"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User created successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputUserDTO.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input data"),
            @ApiResponse(responseCode = "409", description = "User already exists with this email")
    })
    public ResponseEntity<OutputUserDTO> create(@RequestBody CreateUserDTO dto) {
        OutputUserDTO user = createUserUseCase.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing user",
            description = "Updates the user information with the provided ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User updated successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputUserDTO.class))),
            @ApiResponse(responseCode = "404", description = "User not found"),
            @ApiResponse(responseCode = "409", description = "User already exists with this email")
    })
    public ResponseEntity<OutputUserDTO> update(
            @PathVariable
            @Parameter(description = "User ID", required = true)
            Long id,
            @RequestBody UpdateUserDTO dto

    ) {
        OutputUserDTO user = updateUserUseCase.execute(id, dto);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(
            summary = "Delete a user",
            description = "Deletes the user with the provided ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "User deleted successfully"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<Void> delete(
            @PathVariable
            @Parameter(description = "User ID", required = true)
            Long id
    ) {
        deleteUserUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get user by ID",
            description = "Retrieves a user by their ID"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "User found",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = OutputUserDTO.class))),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    public ResponseEntity<OutputUserDTO> getById(
            @PathVariable
            @Parameter(description = "User ID", required = true)
            Long id
    ) {
        OutputUserDTO user = listUserByIdUseCase.execute(id);
        return ResponseEntity.ok(user);
    }

    @GetMapping
    @Operation(
            summary = "List all users",
            description = "Retrieves a paginated list of all users"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Users retrieved successfully",
                    content = @Content(mediaType = "application/json", schema = @Schema(implementation = PaginatedResponseDTO.class)))
    })
    public ResponseEntity<PaginatedResponseDTO<OutputUserDTO>> listAll(
            @RequestParam(defaultValue = "0")
            @Parameter(description = "Page number (0-indexed)")
            int page,
            @RequestParam(defaultValue = "10")
            @Parameter(description = "Page size")
            int size
    ) {
        PaginatedResponseDTO<OutputUserDTO> users = listUsersUseCase.execute(page, size);
        return ResponseEntity.ok(users);
    }
}