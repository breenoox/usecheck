package br.com.usecheck.usersAuth.core.gateway;

public interface IEncryptPassword {
    String encryptPassword(String password);
    boolean verifyPassword(String password, String hashedPassword);
}
