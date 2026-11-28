DROP MATERIALIZED VIEW IF EXISTS court_statistics_mv;

CREATE MATERIALIZED VIEW court_statistics_mv AS
SELECT city, court_type, COUNT(*) AS total_courts
FROM court
GROUP BY city, court_type;

SELECT *
FROM court_statistics_mv
ORDER BY city, court_type;

-- Run this after changing court records:
-- REFRESH MATERIALIZED VIEW court_statistics_mv;
