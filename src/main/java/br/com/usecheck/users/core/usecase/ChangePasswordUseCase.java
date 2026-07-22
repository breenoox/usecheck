package br.com.usecheck.users.core.usecase;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.exception.UserNotFoundException;
import br.com.usecheck.users.core.gateway.IUserGateway;
import br.com.usecheck.usersAuth.core.gateway.IEncryptPassword;

public class ChangePasswordUseCase {

    private final IUserGateway userGateway;
    private final IEncryptPassword encryptPassword;

    public ChangePasswordUseCase(
            IUserGateway userGateway,
            IEncryptPassword encryptPassword
    ) {
        this.userGateway = userGateway;
        this.encryptPassword = encryptPassword;
    }

    public void execute(String email, String newPassword) {
        User user = userGateway.findUserByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email: " + email));

        String hashedPassword = encryptPassword.encryptPassword(newPassword);
        user.changePassword(hashedPassword);

        userGateway.update(user);
    }
}
