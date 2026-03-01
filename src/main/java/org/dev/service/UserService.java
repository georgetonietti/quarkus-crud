package org.dev.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.dev.dto.UserRequestDTO;
import org.dev.dto.UserResponseDTO;
import org.dev.entity.UserEntity;
import org.dev.exception.UserNotFoundException;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        UserEntity user = new UserEntity();
        user.name = userRequestDTO.name();

        user.persist();

        return mapToResponse(user);
    }

    public UserResponseDTO findById(UUID userId) {
        UserEntity user = (UserEntity) UserEntity.findByIdOptional(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return mapToResponse(user);
    }

    public List<UserResponseDTO> findAll(Integer page, Integer pageSize) {
        List<UserEntity> userEntityList = UserEntity.findAll()
                .page(page, pageSize)
                .list();

        return userEntityList
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UserResponseDTO updateUser(UUID userId, UserRequestDTO userRequestDTO) {
        UserEntity user = (UserEntity) UserEntity.findByIdOptional(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.name = userRequestDTO.name();

        user.persist();

        return mapToResponse(user);
    }

    public void deleteById(UUID userId) {
        UserEntity user = (UserEntity) UserEntity.findByIdOptional(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.delete();
    }


    private UserResponseDTO mapToResponse(UserEntity user) {
            return new UserResponseDTO(user.id, user.name);
    }
}
