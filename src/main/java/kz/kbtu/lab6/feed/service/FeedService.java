package kz.kbtu.lab6.feed.service;

import kz.kbtu.lab6.common.event.PostCreatedEvent;
import kz.kbtu.lab6.feed.dto.FeedItemResponse;
import kz.kbtu.lab6.feed.entity.FeedItem;
import kz.kbtu.lab6.feed.repository.FeedItemRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@Service
public class FeedService {

    private static final Logger log = LoggerFactory.getLogger(FeedService.class);

    private final FeedItemRepository feedItemRepository;

    public FeedService(FeedItemRepository feedItemRepository) {
        this.feedItemRepository = feedItemRepository;
    }

    @KafkaListener(
            topics = "${app.kafka.topics.posts}",
            groupId = "feed-group",
            containerFactory = "postCreatedEventKafkaListenerContainerFactory"
    )
    public void consumePostCreated(PostCreatedEvent event) {
        if (event.content() == null || event.content().isBlank()) {
            log.warn("Skipping event {} - content is empty", event.postId());
            return;
        }

        FeedItem feedItem = new FeedItem();
        feedItem.setPostId(event.postId());
        feedItem.setFeedUserId(event.userId());
        feedItem.setAuthorUserId(event.userId());
        feedItem.setContent(event.content());
        feedItem.setHashtags(String.join(",", event.hashtags() == null ? List.of() : event.hashtags()));
        feedItem.setCreatedAt(event.timestamp());
        feedItemRepository.save(feedItem);

        log.info("Adding post {} by user {} to follower feeds - '{}'",
                event.postId(), event.userId(), event.content());
    }

    public List<FeedItemResponse> getFeed(String userId) {
        return feedItemRepository.findAllByFeedUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private FeedItemResponse toResponse(FeedItem entity) {
        return new FeedItemResponse(
                entity.getId(),
                entity.getPostId(),
                entity.getFeedUserId(),
                entity.getAuthorUserId(),
                entity.getContent(),
                parseHashtags(entity.getHashtags()),
                entity.getCreatedAt()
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
