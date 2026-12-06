DROP VIEW IF EXISTS litigant_sues_litigant_view;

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

SELECT * 
FROM litigant_sues_litigant_view
ORDER BY case_number;
