package br.com.usecheck.usersAuth.infra.cryptography;

import br.com.usecheck.usersAuth.core.gateway.IEncryptPassword;
import de.mkammerer.argon2.Argon2;
import de.mkammerer.argon2.Argon2Factory;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ArgonPasswordHasherAdapter implements IEncryptPassword {

    private final Argon2 argon2 = Argon2Factory.create(Argon2Factory.Argon2Types.ARGON2id, 16, 32);

    @Override
    public String encryptPassword(String password) {
        if (password == null)
            return null;

        char[] passwordChars = password.toCharArray();
        try {
            return argon2.hash(3, 65536, 1, passwordChars);
        } finally {
            argon2.wipeArray(passwordChars);
        }
    }

    @Override
    public boolean verifyPassword(String password, String hashedPassword) {
        if (password == null || hashedPassword == null)
            return false;

        char[] passwordChars = password.toCharArray();
        try {
            return argon2.verify(hashedPassword, passwordChars);
        } finally {
            argon2.wipeArray(passwordChars);
        }
    }
}
