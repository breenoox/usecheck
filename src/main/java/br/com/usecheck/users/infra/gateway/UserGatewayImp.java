package br.com.usecheck.users.infra.gateway;

import br.com.usecheck.common.dto.PaginatedResponseDTO;
import br.com.usecheck.users.core.domain.User;
import br.com.usecheck.users.core.gateway.IUserGateway;
import br.com.usecheck.users.infra.entity.UserEntity;
import br.com.usecheck.users.infra.mapper.UserMapper;
import br.com.usecheck.users.infra.repository.UserJpaRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UserGatewayImp implements IUserGateway {

    private final UserJpaRepository userJpaRepository;

    public UserGatewayImp(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = UserMapper.toEntity(user);
        UserEntity savedUserEntity = userJpaRepository.save(userEntity);
        return UserMapper.toDomain(savedUserEntity);
    }

    @Override
    public User update(User user) {
        UserEntity userEntity = UserMapper.toEntity(user);
        UserEntity savedUserEntity = userJpaRepository.save(userEntity);
        return UserMapper.toDomain(savedUserEntity);
    }

    @Override
    public Optional<User> findUserById(Long id) {
        return userJpaRepository.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findUserByEmail(String email) {
        return userJpaRepository.findByEmail(email)
                .map(userDetails -> (UserEntity) userDetails)
                .map(UserMapper::toDomain);
    }

    @Override
    public PaginatedResponseDTO<User> findAllUsers(int page, int size) {
        var pageable = PageRequest.of(page, size);
        var userPage = userJpaRepository.findAll(pageable);
        var users = userPage.getContent().stream().map(UserMapper::toDomain).toList();

        return new PaginatedResponseDTO<>(
                users,
                (int) userPage.getTotalElements(),
                userPage.getTotalPages(),
                userPage.getNumber(),
                userPage.getSize()
        );
    }

    @Override
    public boolean existByEmail(String email) {
        return userJpaRepository.existsByEmail(email);
    }

    @Override
    public void deleteById(Long id) {
        userJpaRepository.deleteById(id);
    }
}
