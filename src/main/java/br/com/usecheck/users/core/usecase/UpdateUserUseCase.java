package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.input.UpdateUserDTO;
import br.com.usecheck.users.core.dto.output.OutputUserDTO;
import br.com.usecheck.users.core.exception.UserExistByEmailException;
import br.com.usecheck.users.core.exception.UserNotFoundException;
import br.com.usecheck.users.core.gateway.IUserGateway;

public class UpdateUserUseCase {

    private IUserGateway userGateway;

    public UpdateUserUseCase(IUserGateway userGateway){
        this.userGateway = userGateway;
    }

    public OutputUserDTO execute(Long id, UpdateUserDTO dto){
        User user = userGateway.findUserById(id).orElseThrow(() -> new UserNotFoundException(id));

        if (user.hasDifferentEmail(dto.email()) && userGateway.existByEmail(dto.email())) {
            throw new UserExistByEmailException(dto.email());
        }

        user.updateUser(
                dto.name(),
                dto.surname(),
                dto.email(),
                dto.password(),
                dto.active(),
                dto.permissionId()
        );

        User updatedUser = userGateway.update(user);
        return updatedUser.toOutput();
    }
}
