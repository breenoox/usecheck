package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.input.CreateUserDTO;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.exception.UserExistByEmailException;
import br.com.usecheck.users.core.gateway.IUserGateway;

public class CreateUserUseCase {

    private final IUserGateway userGateway;

    public CreateUserUseCase(
            IUserGateway userGateway
    ) {
        this.userGateway = userGateway;
    }

    public OutputUserDTO execute(CreateUserDTO dto) {
        if(userGateway.existByEmail(dto.email()))
            throw new UserExistByEmailException("User already exists with email: " + dto.email());

        User newUser = User.newUser(
                dto.name(),
                dto.surname(),
                dto.email(),
                dto.password(),
                dto.permissionId()
        );

        User createdUser = userGateway.save(newUser);
        return createdUser.toOutput();
    }
}
