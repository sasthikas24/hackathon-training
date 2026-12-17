

-- =========================================
-- MODULE 1: AUTHENTICATION AND USER MANAGEMENT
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
-- MODULE 2: CONTENT MANAGEMENT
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
    reviewed_by BIGINT,
    reviewed_at TIMESTAMP,
    review_comments TEXT,
    published_at TIMESTAMP,

    CONSTRAINT uq_post_slug
        UNIQUE (slug),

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

    CONSTRAINT chk_post_scheduled_at
        CHECK (
            (status = 'SCHEDULED' AND scheduled_at IS NOT NULL)
            OR
            (status <> 'SCHEDULED' AND scheduled_at IS NULL)
        ),

    CONSTRAINT fk_post_author
        FOREIGN KEY (author_id)
        REFERENCES app_user(user_id),

    CONSTRAINT fk_post_reviewer
        FOREIGN KEY (reviewed_by)
        REFERENCES app_user(user_id)
);


-- =========================================
-- MODULE 3: CONTENT TAXONOMY
-- =========================================

CREATE TABLE category (
    category_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    category_name VARCHAR(100) UNIQUE NOT NULL,
    description TEXT
);


-- =========================================
-- MODULE 4: TAG MANAGEMENT
-- =========================================

CREATE TABLE tag (
    tag_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    tag_name VARCHAR(100) UNIQUE NOT NULL
);


-- =========================================
-- MODULE 5: POST AND CATEGORY RELATIONSHIP
-- =========================================

CREATE TABLE post_category (
    post_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,

    PRIMARY KEY (post_id, category_id),

    CONSTRAINT fk_post_category_post
        FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_post_category_category
        FOREIGN KEY (category_id)
        REFERENCES category(category_id)
        ON DELETE CASCADE
);


-- =========================================
-- MODULE 6: POST AND TAG RELATIONSHIP
-- =========================================

CREATE TABLE post_tag (
    post_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,

    PRIMARY KEY (post_id, tag_id),

    CONSTRAINT fk_post_tag_post
        FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_post_tag_tag
        FOREIGN KEY (tag_id)
        REFERENCES tag(tag_id)
        ON DELETE CASCADE
);


-- =========================================
-- MODULE 7: COMMENTS AND MODERATION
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
-- MODULE 8: READER BOOKMARKS
-- =========================================

CREATE TABLE bookmark (
    user_id BIGINT NOT NULL,
    post_id BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    PRIMARY KEY (user_id, post_id),

    CONSTRAINT fk_bookmark_user
        FOREIGN KEY (user_id)
        REFERENCES app_user(user_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_bookmark_post
        FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE
);


-- =========================================
-- MODULE 9: POST ANALYTICS
-- =========================================

CREATE TABLE view_stat (
    view_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    post_id BIGINT NOT NULL,
    viewed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_view_stat_post
        FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE
);


-- =========================================
-- MODULE 10: POST REVISION HISTORY
-- =========================================

CREATE TABLE post_revision (
    revision_id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    post_id BIGINT NOT NULL,
    revision_number INTEGER NOT NULL,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    edited_by BIGINT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_revision_post
        FOREIGN KEY (post_id)
        REFERENCES post(post_id)
        ON DELETE CASCADE,

    CONSTRAINT fk_revision_user
        FOREIGN KEY (edited_by)
        REFERENCES app_user(user_id),

    CONSTRAINT chk_revision_number
        CHECK (revision_number > 0),

    CONSTRAINT uq_post_revision
        UNIQUE (post_id, revision_number)
);


-- =========================================
-- MODULE 11: POST REPORTING VIEW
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
-- MODULE 12: DATABASE INDEXES
-- =========================================

-- Helps search posts by title
CREATE INDEX idx_post_title
ON post(title);

-- Helps find posts by publishing status and schedule
CREATE INDEX idx_post_status_scheduled_at
ON post(status, scheduled_at);


-- =========================================
-- MODULE 13: POST WORKFLOW VALIDATION
-- =========================================

CREATE OR REPLACE FUNCTION validate_post_status_transition()
RETURNS TRIGGER
LANGUAGE plpgsql
AS $$
BEGIN
    IF OLD.status = NEW.status THEN
        RETURN NEW;
    END IF;

    IF NOT (
        (OLD.status = 'DRAFT'
            AND NEW.status = 'PENDING_REVIEW')

        OR

        (OLD.status = 'PENDING_REVIEW'
            AND NEW.status IN (
                'DRAFT',
                'PUBLISHED',
                'SCHEDULED',
                'REJECTED'
            ))

        OR

        (OLD.status = 'REJECTED'
            AND NEW.status = 'DRAFT')

        OR

        (OLD.status = 'SCHEDULED'
            AND NEW.status = 'PUBLISHED')
    ) THEN
        RAISE EXCEPTION
            'Invalid post status transition: % -> %',
            OLD.status, NEW.status;
    END IF;

    RETURN NEW;
END;
$$;


CREATE TRIGGER trg_validate_post_status
BEFORE UPDATE OF status ON post
FOR EACH ROW
EXECUTE FUNCTION validate_post_status_transition();


-- =========================================
-- END OF CMS DATABASE SCHEMA
-- =========================================
