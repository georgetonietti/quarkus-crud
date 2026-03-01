package org.dev.dto;

import java.util.UUID;

public record UserResponseDTO(
        UUID id,
        String name
) {
}
