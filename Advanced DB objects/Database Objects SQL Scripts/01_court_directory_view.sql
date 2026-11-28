DROP VIEW IF EXISTS court_directory_view;

CREATE VIEW court_directory_view AS
SELECT court_id, court_name, city, court_type
FROM court;

SELECT *
FROM court_directory_view
ORDER BY court_id;
