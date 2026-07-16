package br.com.usecheck.permissions.infra.config;

import br.com.usecheck.permissions.core.gateway.IPermissionGateway;
import br.com.usecheck.permissions.core.usecase.GetAllPermissionsUseCase;
import br.com.usecheck.permissions.core.usecase.GetPermissionByIdUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PermissionBeanConfig {

    @Bean
    public GetAllPermissionsUseCase getAllPermissionsUseCase(
            IPermissionGateway permissionGateway
    ) {
        return new GetAllPermissionsUseCase(permissionGateway);
    }

    @Bean
    public GetPermissionByIdUseCase getPermissionByIdUseCase(
            IPermissionGateway permissionGateway
    )  {
        return new GetPermissionByIdUseCase(permissionGateway);
    }
}
