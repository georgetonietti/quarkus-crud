package org.dev.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.dev.dto.UserRequestDTO;
import org.dev.dto.UserResponseDTO;
import org.dev.entity.UserEntity;
import org.dev.exception.UserNotFoundException;
import org.dev.repository.UserRepository;

import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDTO createUser(UserRequestDTO userRequestDTO) {
        UserEntity user = new UserEntity();
        user.setName(userRequestDTO.name());

        userRepository.persist(user);

        return mapToResponse(user);
    }

    public UserResponseDTO findById(UUID userId) {
        UserEntity user = userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        return mapToResponse(user);
    }

    public List<UserResponseDTO> findAll(Integer page, Integer pageSize) {
        List<UserEntity> userEntityList = userRepository.findAll()
                .page(page, pageSize)
                .list();

        return userEntityList
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public UserResponseDTO updateUser(UUID userId, UserRequestDTO userRequestDTO) {
        UserEntity user = userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.setName(userRequestDTO.name());

        userRepository.persist(user);

        return mapToResponse(user);
    }

    public void deleteById(UUID userId) {
        UserEntity user = userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        userRepository.delete(user);
    }


    private UserResponseDTO mapToResponse(UserEntity user) {
            return new UserResponseDTO(user.getId(), user.getName());
    }
}
