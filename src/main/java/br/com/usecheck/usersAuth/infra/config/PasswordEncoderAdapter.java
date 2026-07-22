package br.com.usecheck.usersAuth.infra.config;

import br.com.usecheck.usersAuth.core.gateway.IEncryptPassword;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PasswordEncoderAdapter implements PasswordEncoder {

    private final IEncryptPassword encryptPassword;

    @Override
    public String encode(CharSequence rawPassword) {
        return encryptPassword.encryptPassword(rawPassword.toString());
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        return encryptPassword.verifyPassword(rawPassword.toString(), encodedPassword);
    }
}
