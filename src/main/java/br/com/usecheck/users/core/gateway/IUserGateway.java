package br.com.usecheck.users.core.gateway;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.users.core.domain.User;

import java.util.Optional;

public interface IUserGateway {
    User save(User user);
    User update(User user);
    Optional<User> findUserById(Long id);
    Optional<User> findUserByEmail(String email);
    PaginatedResponseDTO<User> findAllUsers(int page, int size);

    boolean existByEmail(String email);
    void deleteById(Long id);
}
