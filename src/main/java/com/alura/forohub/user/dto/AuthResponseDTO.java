package com.alura.forohub.user.dto;

public record AuthResponseDTO(
        String token,
        String type,
        Long userId,
        String username,
        String role
) {
    public AuthResponseDTO(String token, Long userId, String username, String role) {
        this(token, "Bearer", userId, username, role);
    }
}