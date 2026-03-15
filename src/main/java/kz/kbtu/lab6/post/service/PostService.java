package kz.kbtu.lab6.post.service;

import kz.kbtu.lab6.common.event.PostCreatedEvent;
import kz.kbtu.lab6.common.exception.PostNotFoundException;
import kz.kbtu.lab6.post.dto.CreatePostRequest;
import kz.kbtu.lab6.post.dto.PostResponse;
import kz.kbtu.lab6.post.entity.Post;
import kz.kbtu.lab6.post.repository.PostRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {

    private static final String STATUS_PUBLISHED = "PUBLISHED";

    private final PostRepository postRepository;
    private final KafkaTemplate<String, PostCreatedEvent> kafkaTemplate;
    private final String postsTopic;

    public PostService(PostRepository postRepository,
                       KafkaTemplate<String, PostCreatedEvent> kafkaTemplate,
                       @Value("${app.kafka.topics.posts}") String postsTopic) {
        this.postRepository = postRepository;
        this.kafkaTemplate = kafkaTemplate;
        this.postsTopic = postsTopic;
    }

    @Transactional
    public PostResponse createPost(CreatePostRequest request) {
        UUID postId = UUID.randomUUID();
        LocalDateTime timestamp = LocalDateTime.now();

        Post post = new Post();
        post.setId(postId);
        post.setUserId(request.userId());
        post.setContent(request.content());
        post.setHashtags(String.join(",", request.hashtags() == null ? List.of() : request.hashtags()));
        post.setStatus(STATUS_PUBLISHED);
        post.setCreatedAt(timestamp);
        postRepository.save(post);

        PostCreatedEvent event = new PostCreatedEvent(
                postId,
                request.userId(),
                request.content(),
                request.hashtags() == null ? List.of() : request.hashtags(),
                timestamp
        );
        kafkaTemplate.send(postsTopic, postId.toString(), event);

        return toResponse(post);
    }

    @Transactional(readOnly = true)
    public PostResponse getPost(UUID postId) {
        return postRepository.findById(postId)
                .map(this::toResponse)
                .orElseThrow(() -> new PostNotFoundException(postId));
    }

    private PostResponse toResponse(Post post) {
        return new PostResponse(
                post.getId(),
                post.getUserId(),
                post.getContent(),
                parseHashtags(post.getHashtags()),
                post.getStatus(),
                post.getCreatedAt()
        );
    }

    private List<String> parseHashtags(String hashtags) {
        if (hashtags == null || hashtags.isBlank()) {
            return Collections.emptyList();
        }
        return Arrays.stream(hashtags.split(","))
                .filter(value -> !value.isBlank())
                .toList();
    }
}
