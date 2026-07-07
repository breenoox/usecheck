package br.com.usecheck.users.infra.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="name", nullable = false, length = 100)
    private String name;

    @Column(name="surname", nullable = false, length = 100)
    private String surname;

    @Column(name="email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name="password", nullable = false)
    private String password;

    @Column(name="active", nullable = false)
    private boolean active;

    @Column(name="permission_id")
    private Long permission_id;

    @Column(name="created_at")
    private LocalDateTime created_at;

    @Column(name="updated_at")
    private LocalDateTime updated_at;
}
