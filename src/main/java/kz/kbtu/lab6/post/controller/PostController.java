package kz.kbtu.lab6.post.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import kz.kbtu.lab6.common.dto.ApiErrorResponse;
import kz.kbtu.lab6.post.dto.CreatePostRequest;
import kz.kbtu.lab6.post.dto.PostResponse;
import kz.kbtu.lab6.post.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/posts")
@Tag(name = "Posts")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Publish a new post")
    @ApiResponse(responseCode = "201", description = "Post published successfully",
            content = @Content(schema = @Schema(implementation = PostResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid request",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    public PostResponse createPost(
            @RequestBody(description = "Payload used to create and publish a post", required = true)
            @org.springframework.web.bind.annotation.RequestBody @Valid CreatePostRequest request) {
        return postService.createPost(request);
    }

    @GetMapping("/{postId}")
    @Operation(summary = "Get a post by id")
    @ApiResponse(responseCode = "200", description = "Post found",
            content = @Content(schema = @Schema(implementation = PostResponse.class)))
    @ApiResponse(responseCode = "404", description = "Post not found",
            content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    public PostResponse getPostById(
            @Parameter(description = "Unique post id", example = "11111111-1111-1111-1111-111111111111")
            @PathVariable UUID postId) {
        return postService.getPost(postId);
    }
}
