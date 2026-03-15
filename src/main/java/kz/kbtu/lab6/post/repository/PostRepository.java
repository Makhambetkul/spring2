package kz.kbtu.lab6.post.repository;

import kz.kbtu.lab6.post.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PostRepository extends JpaRepository<Post, UUID> {
}
