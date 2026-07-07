package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.exception.UserNotFoundException;
import br.com.usecheck.users.core.gateway.IUserGateway;

public class ListUserByIdUseCase {
    private final IUserGateway userGateway;

    public ListUserByIdUseCase(IUserGateway userGateway){
        this.userGateway = userGateway;
    }

    public OutputUserDTO execute(Long id){
        return userGateway.findUserById(id)
                .map(User::toOutput)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}