package com.alura.forohub.topic.dto;

import com.alura.forohub.topic.Course;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TopicRequestDTO(

        @NotBlank(message = "El título es obligatorio")
        @Size(min = 5, max = 100, message = "El título debe tener entre 5 y 100 caracteres")
        String title,

        @NotBlank(message = "El mensaje es obligatorio")
        @Size(min = 10, message = "El mensaje debe tener al menos 10 caracteres")
        String message,

        @NotNull(message = "El autor es obligatorio")
        Long authorId,

        @NotNull(message = "El curso es obligatorio")
        Course course
) {}