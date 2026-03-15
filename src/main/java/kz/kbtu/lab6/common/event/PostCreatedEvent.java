package kz.kbtu.lab6.common.event;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Schema(description = "Kafka event emitted when a post is created")
public record PostCreatedEvent(
        @Schema(description = "Unique post identifier")
        UUID postId,
        @Schema(description = "Author identifier")
        String userId,
        @Schema(description = "Post content")
        String content,
        @Schema(description = "Post hashtags")
        List<String> hashtags,
        @Schema(description = "Event creation timestamp")
        LocalDateTime timestamp
) {
}
