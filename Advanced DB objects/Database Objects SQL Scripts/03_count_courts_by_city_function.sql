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

SELECT count_courts_by_city('Cairo') AS cairo_court_count;
