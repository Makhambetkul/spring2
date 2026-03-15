CREATE TABLE feed_items (
    id              BIGSERIAL PRIMARY KEY,
    post_id         UUID NOT NULL UNIQUE,
    feed_user_id    VARCHAR(100) NOT NULL,
    author_user_id  VARCHAR(100) NOT NULL,
    content         TEXT NOT NULL,
    hashtags        TEXT,
    created_at      TIMESTAMP NOT NULL
);
