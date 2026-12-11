-- =========================================
-- CMS DATABASE SCHEMA
-- Module: Authentication and User Management
-- =========================================

CREATE TABLE app_user (
    user_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    username VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    role VARCHAR(20) NOT NULL,

    CONSTRAINT chk_user_role
        CHECK (role IN ('ADMIN', 'EDITOR', 'AUTHOR', 'READER'))
);

-- =========================================
-- Module: Content Management
-- =========================================

CREATE TABLE post (
    post_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'DRAFT',
    author_id BIGINT NOT NULL,
    slug VARCHAR(250) NOT NULL,
    seo_title VARCHAR(200),
    meta_description VARCHAR(300),
    scheduled_at TIMESTAMP,

    CONSTRAINT uq_post_slug UNIQUE (slug),

    CONSTRAINT chk_post_status
        CHECK (
            status IN (
                'DRAFT',
                'PENDING_REVIEW',
                'PUBLISHED',
                'SCHEDULED',
                'REJECTED'
            )
        ),

    CONSTRAINT fk_post_author
        FOREIGN KEY (author_id)
        REFERENCES app_user(user_id)
);

-- =========================================
-- Module: Content Taxonomy
-- =========================================

CREATE TABLE category (
    category_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    category_name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT
);

-- =========================================
-- Module: Tags
-- =========================================

CREATE TABLE tag (
    tag_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tag_name VARCHAR(100) UNIQUE NOT NULL
);

-- =========================================
-- Module: Post and Category Relationship
-- =========================================

CREATE TABLE post_category (
    post_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,

    PRIMARY KEY (post_id, category_id),

    FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE,

    FOREIGN KEY (category_id)
        REFERENCES category(category_id)
        ON DELETE CASCADE
);

-- =========================================
-- Module: Post and Tag Relationship
-- =========================================

CREATE TABLE post_tag (
    post_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,

    PRIMARY KEY (post_id, tag_id),

    FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE,

    FOREIGN KEY (tag_id)
        REFERENCES tag(tag_id)
        ON DELETE CASCADE
);

-- =========================================
-- Module: Comments and Moderation
-- =========================================

CREATE TABLE comment (
    comment_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    post_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    comment_text TEXT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',

    CONSTRAINT fk_comment_post
        FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_comment_user
        FOREIGN KEY (user_id)
        REFERENCES app_user(user_id),

    CONSTRAINT chk_comment_status
        CHECK (status IN ('PENDING', 'APPROVED', 'REJECTED'))
);

-- =========================================
-- Module: Reader Bookmarks
-- =========================================

CREATE TABLE bookmark (
    user_id BIGINT NOT NULL,
    post_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (user_id, post_id),

    FOREIGN KEY (user_id)
        REFERENCES app_user(user_id)
        ON DELETE CASCADE,

    FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE
);

-- =========================================
-- Module: Post Analytics
-- =========================================

CREATE TABLE view_stat (
    view_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    post_id BIGINT NOT NULL,
    viewed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE
);

-- =========================================
-- Module: Post Reporting View
-- =========================================

CREATE VIEW post_report AS
SELECT
    p.post_id,
    p.title,
    u.username AS author,
    c.category_name AS category,
    p.status
FROM post p
JOIN app_user u
    ON p.author_id = u.user_id
LEFT JOIN post_category pc
    ON p.post_id = pc.post_id
LEFT JOIN category c
    ON pc.category_id = c.category_id;

    -- =========================================
-- Module: Database Indexes
-- =========================================

CREATE INDEX idx_post_title
ON post(title);