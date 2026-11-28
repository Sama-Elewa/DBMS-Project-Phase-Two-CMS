CREATE INDEX IF NOT EXISTS idx_court_city
ON court (city);

SELECT indexname, indexdef
FROM pg_indexes
WHERE schemaname = 'public'
  AND tablename = 'court'
ORDER BY indexname;
