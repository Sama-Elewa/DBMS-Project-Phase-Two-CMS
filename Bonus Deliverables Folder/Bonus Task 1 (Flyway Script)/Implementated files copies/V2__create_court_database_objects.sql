CREATE VIEW litigant_sues_litigant_view AS
SELECT
    relationship.case_number,
    court_case.case_type,
    court_case.filing_date,
    court_case.case_status,
    court_case.court_id,
    plaintiff.litigant_id AS plaintiff_litigant_id,
    plaintiff.first_name AS plaintiff_first_name,
    plaintiff.last_name AS plaintiff_last_name,
    plaintiff.contact_info AS plaintiff_contact_info,
    plaintiff.address AS plaintiff_address,
    plaintiff.age AS plaintiff_age,
    plaintiff.ssn AS plaintiff_ssn,
    plaintiff.criminal_record AS plaintiff_criminal_record,
    plaintiff.financial_status AS plaintiff_financial_status,
    plaintiff.psychological_status AS plaintiff_psychological_status,
    plaintiff.position AS plaintiff_position,
    defendant.litigant_id AS defendant_litigant_id,
    defendant.first_name AS defendant_first_name,
    defendant.last_name AS defendant_last_name,
    defendant.contact_info AS defendant_contact_info,
    defendant.address AS defendant_address,
    defendant.age AS defendant_age,
    defendant.ssn AS defendant_ssn,
    defendant.criminal_record AS defendant_criminal_record,
    defendant.financial_status AS defendant_financial_status,
    defendant.psychological_status AS defendant_psychological_status,
    defendant.position AS defendant_position
FROM litigant_sues_litigant AS relationship
JOIN litigant AS plaintiff
    ON plaintiff.litigant_id = relationship.plaintiff_id
JOIN litigant AS defendant
    ON defendant.litigant_id = relationship.defendant_id
JOIN court_case
    ON court_case.case_number = relationship.case_number;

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

CREATE INDEX IF NOT EXISTS idx_court_case_court_filing_date
ON court_case (court_id, filing_date);

CREATE INDEX IF NOT EXISTS idx_court_case_status_filing_date
ON court_case (case_status, filing_date);

CREATE INDEX IF NOT EXISTS idx_hearing_case_date_time
ON hearing (case_number, hearing_date, hearing_time);

CREATE INDEX IF NOT EXISTS idx_verdict_date
ON verdict (verdict_date);
