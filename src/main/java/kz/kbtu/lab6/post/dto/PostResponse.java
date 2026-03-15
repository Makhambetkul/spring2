package kz.kbtu.lab6.post.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Schema(description = "Published post response")
public record PostResponse(
        @Schema(description = "Post id")
        UUID postId,
        @Schema(description = "User id", example = "u1")
        String userId,
        @Schema(description = "Post content")
        String content,
        @Schema(description = "Post hashtags")
        List<String> hashtags,
        @Schema(description = "Publication status", example = "PUBLISHED")
        String status,
        @Schema(description = "Creation time")
        LocalDateTime createdAt
) {
}
