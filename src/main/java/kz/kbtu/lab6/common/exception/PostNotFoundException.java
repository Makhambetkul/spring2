package kz.kbtu.lab6.common.exception;

import java.util.UUID;

public class PostNotFoundException extends RuntimeException {

    public PostNotFoundException(UUID postId) {
        super("Post with id %s was not found".formatted(postId));
    }
}
