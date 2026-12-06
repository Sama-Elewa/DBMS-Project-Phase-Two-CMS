DROP MATERIALIZED VIEW IF EXISTS court_statistics_mv;
DROP MATERIALIZED VIEW IF EXISTS department_statistics_mv;

CREATE MATERIALIZED VIEW department_statistics_mv AS
SELECT
    d.department_number,
    d.department_name,
    COUNT(e.ssn) AS employee_count,
    COALESCE(SUM(e.salary), 0) AS total_salary,
    ROUND(AVG(e.salary), 2) AS average_salary,
    MIN(e.salary) AS minimum_salary,
    MAX(e.salary) AS maximum_salary
FROM department AS d
LEFT JOIN employee AS e
    ON e.court_id = d.court_id
   AND e.department_number = d.department_number
GROUP BY
    d.department_number,
    d.department_name;

SELECT *
FROM department_statistics_mv
ORDER BY department_number, department_name;

-- Run this after changing department or employee records:
-- REFRESH MATERIALIZED VIEW department_statistics_mv;
