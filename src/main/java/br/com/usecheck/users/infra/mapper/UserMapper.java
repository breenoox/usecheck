package br.com.usecheck.users.infra.mapper;

import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.dto.UserPersistenceDTO;
import br.com.usecheck.users.infra.entity.UserEntity;

public class UserMapper {

    public static UserEntity toEntity(User user) {

        UserPersistenceDTO userPersistenceDTO = user.toPersistence();

        return new UserEntity(
                userPersistenceDTO.id(),
                userPersistenceDTO.name(),
                userPersistenceDTO.surname(),
                userPersistenceDTO.email(),
                userPersistenceDTO.password(),
                userPersistenceDTO.active(),
                userPersistenceDTO.permissionId(),
                userPersistenceDTO.createdAt(),
                userPersistenceDTO.updatedAt()
        );
    }

    public static User toDomain(UserEntity userEntity) {
        return User.toRestore(
                userEntity.getId(),
                userEntity.getName(),
                userEntity.getSurname(),
                userEntity.getEmail(),
                userEntity.getPassword(),
                userEntity.isActive(),
                userEntity.getPermission_id(),
                userEntity.getCreated_at(),
                userEntity.getUpdated_at()
        );
    }
}
