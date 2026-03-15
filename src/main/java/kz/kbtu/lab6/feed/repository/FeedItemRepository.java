package kz.kbtu.lab6.feed.repository;

import kz.kbtu.lab6.feed.entity.FeedItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedItemRepository extends JpaRepository<FeedItem, Long> {

    List<FeedItem> findAllByFeedUserIdOrderByCreatedAtDesc(String feedUserId);
}
