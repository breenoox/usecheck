package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.input.CreateUserDTO;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.exception.UserExistByEmailException;
import br.com.usecheck.users.core.gateway.IUserGateway;
import br.com.usecheck.usersAuth.core.gateway.IEncryptPassword;

public class CreateUserUseCase {

    private final IUserGateway userGateway;
    private final IEncryptPassword encryptPassword;

    public CreateUserUseCase(
            IUserGateway userGateway,
            IEncryptPassword encryptPassword
    ) {
        this.userGateway = userGateway;
        this.encryptPassword = encryptPassword;
    }

    public OutputUserDTO execute(CreateUserDTO dto) {
        if(userGateway.existByEmail(dto.email()))
            throw new UserExistByEmailException("User already exists with email: " + dto.email());

        String hashedPassword = encryptPassword.encryptPassword(dto.password());

        User newUser = User.newUser(
                dto.name(),
                dto.surname(),
                dto.email(),
                hashedPassword,
                dto.permissionId()
        );

        User createdUser = userGateway.save(newUser);
        return createdUser.toOutput();
    }
}
