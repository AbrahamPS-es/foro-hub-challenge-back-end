package com.alura.forohub.topic;

import com.alura.forohub.infra.exception.DuplicateTopicException;
import com.alura.forohub.topic.dto.TopicRequestDTO;
import com.alura.forohub.topic.dto.TopicResponseDTO;
import com.alura.forohub.topic.dto.TopicUpdateDTO;
import com.alura.forohub.user.User;
import com.alura.forohub.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import jakarta.validation.Valid;
import java.net.URI;

@RestController
@RequestMapping("/topics")
public class TopicController {

    @Autowired
    private TopicRepository topicRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping
    public ResponseEntity<TopicResponseDTO> createTopic(
            @RequestBody @Valid TopicRequestDTO request,
            UriComponentsBuilder uriBuilder) {

        if (topicRepository.existsByTitleIgnoreCaseAndMessageIgnoreCase(
                request.title(), request.message())) {
            throw new DuplicateTopicException("Ya existe un tópico con el mismo título y mensaje");
        }

        User author = userRepository.findById(request.authorId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con ID: " + request.authorId()));

        Topic topic = new Topic();
        topic.setTitle(request.title());
        topic.setMessage(request.message());
        topic.setAuthor(author);
        topic.setCourse(request.course());
        topic.setStatus(true);

        Topic savedTopic = topicRepository.save(topic);

        URI location = uriBuilder.path("/topics/{id}")
                .buildAndExpand(savedTopic.getId())
                .toUri();

        return ResponseEntity.created(location)
                .body(new TopicResponseDTO(savedTopic));
    }

    @GetMapping
    public ResponseEntity<Page<TopicResponseDTO>> listAllTopics(
            @PageableDefault(size = 10, sort = "createdAt", direction = Sort.Direction.DESC)
            Pageable pageable) {

        Page<Topic> page = topicRepository.findAll(pageable);
        Page<TopicResponseDTO> dtoPage = page.map(TopicResponseDTO::new);

        return ResponseEntity.ok(dtoPage);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicResponseDTO> getTopicById(@PathVariable Long id) {
        return topicRepository.findById(id)
                .map(topic -> ResponseEntity.ok(new TopicResponseDTO(topic)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicResponseDTO> updateTopic(
            @PathVariable Long id,
            @RequestBody @Valid TopicRequestDTO request) {

        return topicRepository.findById(id)
                .map(topic -> {
                    User author = userRepository.findById(request.authorId())
                            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

                    topic.setTitle(request.title());
                    topic.setMessage(request.message());
                    topic.setAuthor(author);
                    topic.setCourse(request.course());

                    Topic updatedTopic = topicRepository.save(topic);
                    return ResponseEntity.ok(new TopicResponseDTO(updatedTopic));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TopicResponseDTO> partialUpdateTopic(
            @PathVariable Long id,
            @RequestBody @Valid TopicUpdateDTO updateDTO) {

        return topicRepository.findById(id)
                .map(topic -> {
                    if (updateDTO.title() != null) {
                        topic.setTitle(updateDTO.title());
                    }
                    if (updateDTO.message() != null) {
                        topic.setMessage(updateDTO.message());
                    }
                    if (updateDTO.status() != null) {
                        topic.setStatus(updateDTO.status());
                    }
                    // Nota: No actualizamos el autor en PATCH

                    Topic updatedTopic = topicRepository.save(topic);
                    return ResponseEntity.ok(new TopicResponseDTO(updatedTopic));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTopic(@PathVariable Long id) {
        if (!topicRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        topicRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/soft")
    public ResponseEntity<Void> softDeleteTopic(@PathVariable Long id) {
        return topicRepository.findById(id)
                .map(topic -> {
                    topic.setStatus(false);
                    topicRepository.save(topic);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }
}