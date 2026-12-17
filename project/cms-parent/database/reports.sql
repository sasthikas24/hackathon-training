
-- =========================================
-- REPORT 1: Posts written by each author
-- =========================================

SELECT
    u.username AS author_name,
    COUNT(p.post_id) AS total_posts
FROM app_user u
LEFT JOIN post p ON u.user_id = p.author_id
WHERE u.role = 'AUTHOR'
GROUP BY u.user_id, u.username
ORDER BY total_posts DESC;


-- =========================================
-- REPORT 2: Posts grouped by status
-- =========================================

SELECT
    status,
    COUNT(*) AS total_posts
FROM post
GROUP BY status
ORDER BY total_posts DESC;


-- =========================================
-- REPORT 3: Most popular posts by views
-- =========================================

SELECT
    p.title,
    COUNT(v.view_id) AS total_views
FROM post p
LEFT JOIN view_stat v ON p.post_id = v.post_id
GROUP BY p.post_id, p.title
ORDER BY total_views DESC
LIMIT 10;


-- =========================================
-- REPORT 4: Most active commenters
-- =========================================

SELECT
    u.username,
    COUNT(c.comment_id) AS total_comments
FROM app_user u
JOIN comment c ON u.user_id = c.user_id
WHERE c.status = 'APPROVED'
GROUP BY u.user_id, u.username
HAVING COUNT(c.comment_id) >= 1
ORDER BY total_comments DESC;


-- =========================================
-- REPORT 5: Category-wise published posts
-- =========================================

SELECT
    cat.category_name,
    COUNT(p.post_id) AS published_posts
FROM category cat
JOIN post_category pc ON cat.category_id = pc.category_id
JOIN post p ON pc.post_id = p.post_id
WHERE p.status = 'PUBLISHED'
GROUP BY cat.category_id, cat.category_name
HAVING COUNT(p.post_id) >= 1
ORDER BY published_posts DESC;
