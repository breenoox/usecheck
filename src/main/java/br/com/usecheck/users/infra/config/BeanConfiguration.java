package br.com.usecheck.users.infra.config;

import br.com.usecheck.users.core.gateway.IUserGateway;
import br.com.usecheck.users.core.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public CreateUserUseCase createUserUseCase(
            IUserGateway userGateway
    ) {
        return new CreateUserUseCase(userGateway);
    }

    @Bean
    public DeleteUserUseCase deleteUserUseCase(
            IUserGateway userGateway
    ) {
        return new DeleteUserUseCase(userGateway);
    }

    @Bean
    public ListUsersUseCase listUsersUseCase(
            IUserGateway userGateway
    ) {
        return new ListUsersUseCase(userGateway);
    }

    @Bean
    public ListUserByIdUseCase listUserByIdUseCase(
            IUserGateway userGateway
    ) {
        return new ListUserByIdUseCase(userGateway);
    }

    @Bean
    public UpdateUserUseCase updateUserUseCase(
            IUserGateway userGateway
    ) {
        return new UpdateUserUseCase(userGateway);
    }
}