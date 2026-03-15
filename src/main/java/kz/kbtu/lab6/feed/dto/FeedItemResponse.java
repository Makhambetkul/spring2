package kz.kbtu.lab6.feed.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Schema(description = "Feed item returned from the feed service")
public record FeedItemResponse(
        @Schema(description = "Feed item id")
        Long id,
        @Schema(description = "Post id")
        UUID postId,
        @Schema(description = "Feed owner id", example = "u1")
        String userId,
        @Schema(description = "Author id", example = "u1")
        String authorId,
        @Schema(description = "Post content")
        String content,
        @Schema(description = "Hashtags attached to the post")
        List<String> hashtags,
        @Schema(description = "Time when the item was added to the feed")
        LocalDateTime createdAt
) {
}
