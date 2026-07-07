package br.com.usecheck.users.core.usecase;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.gateway.IUserGateway;

import java.util.List;

public class ListUsersUseCase {

    private final IUserGateway userGateway;

    public ListUsersUseCase(IUserGateway userGateway) {
        this.userGateway = userGateway;
    }

    public PaginatedResponseDTO<OutputUserDTO> execute(int page, int size) {
        PaginatedResponseDTO<User> paginatedUsers = userGateway.findAllUsers(page, size);

        List<OutputUserDTO> outputUsers = paginatedUsers
                .items()
                .stream()
                .map(User::toOutput)
                .toList();

        return new PaginatedResponseDTO<>(
                outputUsers,
                paginatedUsers.totalItems(),
                paginatedUsers.totalPages(),
                paginatedUsers.currentPage(),
                paginatedUsers.pageSize()
        );
    }
}
