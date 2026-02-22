package com.alura.forohub.topic.dto;

import com.alura.forohub.topic.Topic;
import com.alura.forohub.topic.Course;
import java.time.LocalDateTime;

public record TopicResponseDTO(
        Long id,
        String title,
        String message,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        Boolean status,
        Long authorId,
        String authorName,
        Course course
) {
    public TopicResponseDTO(Topic topic) {
        this(
                topic.getId(),
                topic.getTitle(),
                topic.getMessage(),
                topic.getCreatedAt(),
                topic.getUpdatedAt(),
                topic.getStatus(),
                topic.getAuthor() != null ? topic.getAuthor().getId() : null,
                topic.getAuthor() != null ? topic.getAuthor().getUsername() : null,
                topic.getCourse()
        );
    }
}