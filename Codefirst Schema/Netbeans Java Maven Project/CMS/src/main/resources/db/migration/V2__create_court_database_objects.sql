CREATE VIEW court_directory_view AS
SELECT court_id, court_name, city, court_type
FROM court;

CREATE MATERIALIZED VIEW court_statistics_mv AS
SELECT city, court_type, COUNT(*) AS total_courts
FROM court
GROUP BY city, court_type;

CREATE OR REPLACE FUNCTION count_courts_by_city(requested_city VARCHAR)
RETURNS BIGINT
LANGUAGE plpgsql
AS $$
DECLARE
    matching_count BIGINT;
BEGIN
    SELECT COUNT(*)
    INTO matching_count
    FROM court
    WHERE LOWER(city) = LOWER(requested_city);

    RETURN matching_count;
END;
$$;

CREATE OR REPLACE PROCEDURE rename_court(
    requested_court_id INTEGER,
    requested_name VARCHAR
)
LANGUAGE plpgsql
AS $$
BEGIN
    IF requested_name IS NULL OR BTRIM(requested_name) = '' THEN
        RAISE EXCEPTION 'Court name cannot be empty';
    END IF;

    UPDATE court
    SET court_name = requested_name
    WHERE court_id = requested_court_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Court with ID % does not exist', requested_court_id;
    END IF;
END;
$$;

CREATE INDEX idx_court_city ON court (city);
