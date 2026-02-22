package com.alura.forohub.topic.dto;

import jakarta.validation.constraints.Size;

public record TopicUpdateDTO(

        @Size(min = 5, max = 100, message = "El título debe tener entre 5 y 100 caracteres")
        String title,

        @Size(min = 10, message = "El mensaje debe tener al menos 10 caracteres")
        String message,

        Boolean status
) {}