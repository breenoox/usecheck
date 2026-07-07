package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.exception.UserNotFoundException;
import br.com.usecheck.users.core.gateway.IUserGateway;

public class DeleteUserUseCase {

    private final IUserGateway userGateway;

    public DeleteUserUseCase(IUserGateway userGateway){
        this.userGateway = userGateway;
    }

    public void execute(Long id){
        userGateway.findUserById(id).orElseThrow(() -> new UserNotFoundException(id));
        userGateway.deleteById(id);
    }
}
