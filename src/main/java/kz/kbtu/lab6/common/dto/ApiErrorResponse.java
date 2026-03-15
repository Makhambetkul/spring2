package kz.kbtu.lab6.common.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Error response payload")
public record ApiErrorResponse(
        @Schema(description = "HTTP status code", example = "404")
        int status,
        @Schema(description = "Error reason", example = "Not Found")
        String error,
        @Schema(description = "Detailed error message", example = "Post with id 11111111-1111-1111-1111-111111111111 was not found")
        String message,
        @Schema(description = "Request path", example = "/posts/11111111-1111-1111-1111-111111111111")
        String path,
        @Schema(description = "Validation error details")
        List<String> details,
        @Schema(description = "Timestamp when the error occurred")
        LocalDateTime timestamp
) {
}
