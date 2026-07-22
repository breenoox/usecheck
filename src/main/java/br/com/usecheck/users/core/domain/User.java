package br.com.usecheck.users.core.domain;

import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.dto.UserPersistenceDTO;

import java.time.LocalDateTime;
import java.util.Objects;

public class User {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String password;
    private boolean active;
    private Long permission_id;
    private LocalDateTime created_at;
    private LocalDateTime updated_at;

    private User(
            Long id,
            String name,
            String surname,
            String email,
            String password,
            boolean active,
            Long permission_id,
            LocalDateTime created_at,
            LocalDateTime updated_at
    ) {
        this.id = id;
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.surname = Objects.requireNonNull(surname, "Surname cannot be null");
        this.email = Objects.requireNonNull(email, "Email cannot be null");
        this.password = Objects.requireNonNull(password, "Password cannot be null");
        this.active = active;
        this.permission_id = permission_id;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public static User newUser(
            String name,
            String surname,
            String email,
            String password,
            Long permission_id
    ) {
        return new User(
                null,
                name,
                surname,
                email,
                password,
                true,
                permission_id,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }

    public void updateUser(
            String name,
            String surname,
            String email,
            String password,
            boolean active,
            Long permission_id
    ) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.password = password;
        this.active = active;
        this.permission_id = permission_id;
    }

    public void changePassword(String hashedPassword) {
        this.password = Objects.requireNonNull(hashedPassword, "Password cannot be null");
    }

    public OutputUserDTO toOutput() {
        return new OutputUserDTO(
                this.id,
                this.name,
                this.surname,
                this.email,
                this.active,
                this.permission_id,
                this.created_at
        );
    }

    public UserPersistenceDTO toPersistence() {
        return new UserPersistenceDTO(
                this.id,
                this.name,
                this.surname,
                this.email,
                this.password,
                this.active,
                this.permission_id,
                this.created_at,
                this.updated_at
        );
    }

    public static User toRestore(
            Long id,
            String name,
            String surname,
            String email,
            String password,
            boolean active,
            Long permission_id,
            LocalDateTime created_at,
            LocalDateTime updated_at
    ) {
        return new User(
                id,
                name,
                surname,
                email,
                password,
                active,
                permission_id,
                created_at,
                updated_at
        );
    }

    public boolean hasDifferentEmail(String email) {
        return !this.email.equals(email);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public boolean isActive() {
        return active;
    }

    public Long getPermissionId() {
        return permission_id;
    }

    public LocalDateTime getCreatedAt() {
        return created_at;
    }

    public LocalDateTime getUpdatedAt() {
        return updated_at;
    }
}