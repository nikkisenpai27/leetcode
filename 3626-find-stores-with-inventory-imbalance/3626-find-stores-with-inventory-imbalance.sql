# Write your MySQL query statement below
WITH RankedInventory AS (
    SELECT 
        store_id,
        product_name,
        quantity,
        price,
        RANK() OVER (PARTITION BY store_id ORDER BY price DESC) AS rk_exp,
        RANK() OVER (PARTITION BY store_id ORDER BY price ASC) AS rk_cheap,
        COUNT(*) OVER (PARTITION BY store_id) AS product_count
    FROM inventory
)
SELECT 
    s.store_id,
    s.store_name,
    s.location,
    exp.product_name AS most_exp_product,
    cheap.product_name AS cheapest_product,
    ROUND(cheap.quantity / exp.quantity, 2) AS imbalance_ratio
FROM RankedInventory exp
JOIN RankedInventory cheap 
    ON exp.store_id = cheap.store_id 
    AND exp.rk_exp = 1 
    AND cheap.rk_cheap = 1
JOIN stores s ON exp.store_id = s.store_id
WHERE exp.product_count >= 3
    AND exp.quantity < cheap.quantity
ORDER BY imbalance_ratio DESC, s.store_name ASC;