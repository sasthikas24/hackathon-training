
-- =========================================
-- CMS SAMPLE DATA
-- Database: PostgreSQL
-- =========================================

BEGIN;

-- =========================================
-- 1. USERS (20)
-- =========================================

INSERT INTO app_user (username, email, role)
SELECT
    'cms_user_' || LPAD(n::TEXT, 2, '0'),
    'cms_user_' || LPAD(n::TEXT, 2, '0') || '@example.com',
    CASE
        WHEN n = 1 THEN 'ADMIN'
        WHEN n BETWEEN 2 AND 3 THEN 'EDITOR'
        WHEN n BETWEEN 4 AND 8 THEN 'AUTHOR'
        ELSE 'READER'
    END
FROM generate_series(1, 20) AS n;


-- =========================================
-- 2. CATEGORIES (20)
-- =========================================

INSERT INTO category (category_name, description)
SELECT
    'CMS Category ' || LPAD(n::TEXT, 2, '0'),
    'Description for CMS category ' || n
FROM generate_series(1, 20) AS n;


-- =========================================
-- 3. TAGS (20)
-- =========================================

INSERT INTO tag (tag_name)
SELECT
    'cms-tag-' || LPAD(n::TEXT, 2, '0')
FROM generate_series(1, 20) AS n;


-- =========================================
-- 4. POSTS (20)
-- =========================================

INSERT INTO post (
    title,
    content,
    status,
    author_id,
    slug,
    seo_title,
    meta_description,
    scheduled_at,
    reviewed_by,
    reviewed_at,
    review_comments,
    published_at
)
SELECT
    'CMS Sample Post ' || LPAD(g.n::TEXT, 2, '0'),
    'This is sample blog content for post ' || g.n,

    CASE
        WHEN g.n <= 8 THEN 'DRAFT'
        WHEN g.n <= 12 THEN 'PENDING_REVIEW'
        WHEN g.n <= 16 THEN 'PUBLISHED'
        WHEN g.n <= 18 THEN 'SCHEDULED'
        ELSE 'REJECTED'
    END,

    a.user_id,

    'cms-sample-post-' || LPAD(g.n::TEXT, 2, '0'),
    'SEO Title for CMS Post ' || g.n,
    'Meta description for CMS post ' || g.n,

    CASE
        WHEN g.n BETWEEN 17 AND 18
        THEN CURRENT_TIMESTAMP + INTERVAL '1 day'
        ELSE NULL
    END,

    CASE
        WHEN g.n >= 9 THEN e.user_id
        ELSE NULL
    END,

    CASE
        WHEN g.n >= 9 THEN CURRENT_TIMESTAMP
        ELSE NULL
    END,

    CASE
        WHEN g.n >= 19 THEN 'Changes requested by editor'
        ELSE NULL
    END,

    CASE
        WHEN g.n BETWEEN 13 AND 16 THEN CURRENT_TIMESTAMP
        ELSE NULL
    END

FROM generate_series(1, 20) AS g(n)

JOIN app_user a
    ON a.email =
       'cms_user_' ||
       LPAD((4 + ((g.n - 1) % 5))::TEXT, 2, '0') ||
       '@example.com'

CROSS JOIN app_user e

WHERE e.email = 'cms_user_02@example.com';


-- =========================================
-- 5. POST-CATEGORY RELATIONSHIPS (20)
-- =========================================

INSERT INTO post_category (post_id, category_id)
SELECT
    p.post_id,
    c.category_id
FROM generate_series(1, 20) AS g(n)
JOIN post p
    ON p.slug = 'cms-sample-post-' || LPAD(g.n::TEXT, 2, '0')
JOIN category c
    ON c.category_name = 'CMS Category ' || LPAD(g.n::TEXT, 2, '0');


-- =========================================
-- 6. POST-TAG RELATIONSHIPS (40)
-- Two tags per post
-- =========================================

INSERT INTO post_tag (post_id, tag_id)
SELECT
    p.post_id,
    t.tag_id
FROM generate_series(1, 40) AS g(n)
JOIN post p
    ON p.slug =
       'cms-sample-post-' ||
       LPAD(((g.n - 1) / 2 + 1)::TEXT, 2, '0')
JOIN tag t
    ON t.tag_name =
       'cms-tag-' ||
       LPAD(((g.n - 1) % 20 + 1)::TEXT, 2, '0');


-- =========================================
-- 7. COMMENTS (20)
-- =========================================

INSERT INTO comment (
    post_id,
    user_id,
    comment_text,
    status
)
SELECT
    p.post_id,
    u.user_id,
    'Sample reader comment number ' || g.n,

    CASE
        WHEN g.n % 3 = 0 THEN 'APPROVED'
        WHEN g.n % 3 = 1 THEN 'PENDING'
        ELSE 'REJECTED'
    END

FROM generate_series(1, 20) AS g(n)

JOIN post p
    ON p.slug = 'cms-sample-post-' || LPAD(g.n::TEXT, 2, '0')

JOIN app_user u
    ON u.email =
       'cms_user_' ||
       LPAD((9 + ((g.n - 1) % 12))::TEXT, 2, '0') ||
       '@example.com';


-- =========================================
-- 8. BOOKMARKS (20)
-- =========================================

INSERT INTO bookmark (user_id, post_id)
SELECT
    u.user_id,
    p.post_id
FROM generate_series(1, 20) AS g(n)

JOIN app_user u
    ON u.email =
       'cms_user_' ||
       LPAD((9 + ((g.n - 1) % 12))::TEXT, 2, '0') ||
       '@example.com'

JOIN post p
    ON p.slug = 'cms-sample-post-' || LPAD(g.n::TEXT, 2, '0');


-- =========================================
-- 9. POST VIEW STATISTICS (40)
-- =========================================

INSERT INTO view_stat (post_id, viewed_at)
SELECT
    p.post_id,
    CURRENT_TIMESTAMP - (g.n * INTERVAL '1 hour')
FROM generate_series(1, 40) AS g(n)

JOIN post p
    ON p.slug =
       'cms-sample-post-' ||
       LPAD(((g.n - 1) % 20 + 1)::TEXT, 2, '0');


-- =========================================
-- 10. POST REVISION HISTORY (20)
-- =========================================

INSERT INTO post_revision (
    post_id,
    revision_number,
    title,
    content,
    edited_by
)
SELECT
    p.post_id,
    1,
    p.title,
    p.content,
    p.author_id
FROM post p
WHERE p.slug LIKE 'cms-sample-post-%';


COMMIT;

-- =========================================
-- END OF CMS SAMPLE DATA
-- =========================================
