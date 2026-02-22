package com.alura.forohub.topic;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TopicRepository extends JpaRepository<Topic, Long> {

    boolean existsByTitleIgnoreCaseAndMessageIgnoreCase(String title, String message);

    Page<Topic> findByCourse(Course course, Pageable pageable);

    Page<Topic> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<Topic> findByAuthorId(Long authorId, Pageable pageable);

    Page<Topic> findByStatusTrue(Pageable pageable);

    @Query("SELECT t FROM Topic t WHERE " +
            "LOWER(t.title) LIKE LOWER(CONCAT('%', :search, '%')) OR " +
            "LOWER(t.message) LIKE LOWER(CONCAT('%', :search, '%'))")
    Page<Topic> searchByTitleOrMessage(@Param("search") String search, Pageable pageable);

    Long countByAuthorId(Long authorId);

    boolean existsByTitleIgnoreCaseAndMessageIgnoreCaseAndIdNot(
            String title, String message, Long id);
}