package kz.kbtu.lab6.feed.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotBlank;
import kz.kbtu.lab6.common.dto.ApiErrorResponse;
import kz.kbtu.lab6.feed.dto.FeedItemResponse;
import kz.kbtu.lab6.feed.service.FeedService;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Validated
@RestController
@RequestMapping("/feed")
@Tag(name = "Feed")
public class FeedController {

    private final FeedService feedService;

    public FeedController(FeedService feedService) {
        this.feedService = feedService;
    }

    @GetMapping
    @Operation(summary = "Get feed items for a user")
    @ApiResponse(responseCode = "200", description = "Feed items returned successfully",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = FeedItemResponse.class))))
    @ApiResponse(responseCode = "400", description = "Invalid request",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    public List<FeedItemResponse> getFeed(
            @Parameter(description = "User ID whose feed should be returned", example = "u1")
            @RequestParam @NotBlank String userId) {
        return feedService.getFeed(userId);
    }
}
