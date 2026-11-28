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

-- Check the current value, call the procedure, then check again.
SELECT court_id, court_name FROM court WHERE court_id = 1;
CALL rename_court(1, 'Cairo Civil AND Commercial Court');
SELECT court_id, court_name FROM court WHERE court_id = 1;
