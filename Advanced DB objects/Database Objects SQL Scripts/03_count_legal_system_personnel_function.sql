CREATE OR REPLACE FUNCTION count_legal_system_personnel()
RETURNS BIGINT
LANGUAGE plpgsql
AS $$
DECLARE
    total_personnel BIGINT;
BEGIN
    SELECT
        (SELECT COUNT(*) FROM legal_professional)
        +
        (SELECT COUNT(*) FROM lawyer)
    INTO total_personnel;

    RETURN total_personnel;
END;
$$;

SELECT count_legal_system_personnel() AS total_legal_system_personnel;
