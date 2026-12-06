CREATE INDEX IF NOT EXISTS idx_court_case_court_filing_date
ON court_case (court_id, filing_date);

CREATE INDEX IF NOT EXISTS idx_court_case_status_filing_date
ON court_case (case_status, filing_date);

CREATE INDEX IF NOT EXISTS idx_hearing_case_date_time
ON hearing (case_number, hearing_date, hearing_time);

CREATE INDEX IF NOT EXISTS idx_verdict_date
ON verdict (verdict_date);

SELECT tablename, indexname, indexdef
FROM pg_indexes
WHERE schemaname = 'public'
  AND tablename IN ('court_case', 'hearing', 'verdict')
ORDER BY tablename, indexname;
