package kz.kbtu.lab6.post.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

@Schema(description = "Request payload used to publish a new post")
public record CreatePostRequest(
        @Schema(description = "ID of the user creating the post", example = "user-42")
        @NotBlank(message = "userId must not be blank")
        String userId,
        @Schema(description = "Post content, max 280 characters", example = "Hello Kafka!")
        @NotBlank(message = "content must not be blank")
        @Size(max = 280, message = "content must not be longer than 280 characters")
        String content,
        @Schema(description = "List of hashtags without #", example = "[\"kafka\", \"spring\"]")
        List<String> hashtags
) {
}
