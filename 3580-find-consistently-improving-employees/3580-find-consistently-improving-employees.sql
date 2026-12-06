# Write your MySQL query statement below
WITH Ranked AS (
    SELECT
        e.employee_id,
        e.name,
        pr.rating,
        ROW_NUMBER() OVER (
            PARTITION BY e.employee_id
            ORDER BY pr.review_date DESC
        ) AS rn,
        LAG(pr.rating) OVER (
            PARTITION BY e.employee_id
            ORDER BY pr.review_date DESC
        ) AS prev_rating
    FROM employees e
    JOIN performance_reviews pr
        ON e.employee_id = pr.employee_id
)
SELECT
    employee_id,
    name,
    MAX(rating) - MIN(rating) AS improvement_score
FROM Ranked
WHERE rn <= 3
GROUP BY employee_id, name
HAVING COUNT(*) = 3
   AND SUM(CASE WHEN prev_rating > rating THEN 1 ELSE 0 END) = 2
ORDER BY improvement_score DESC, name ASC;