-- Run on an authorized copy. Output contains metadata and counts, never application rows.
BEGIN TRANSACTION ISOLATION LEVEL REPEATABLE READ READ ONLY;
SET LOCAL statement_timeout = '30s';
SELECT current_database(), current_schema(), current_setting('server_version');
SELECT extname, extversion FROM pg_extension ORDER BY extname;
SELECT to_regclass('public.flyway_schema_history') AS history_table;
-- Missing history on a populated database requires investigation before startup.
SELECT installed_rank, version, type, script, checksum, success
FROM public.flyway_schema_history ORDER BY installed_rank;
SELECT table_name, column_name, data_type, character_maximum_length
FROM information_schema.columns
WHERE table_schema = 'public' AND (table_name, column_name) IN (
    ('employee','nic_number'), ('vehicle_type','type_code'), ('vehicle','vehicle_model'),
    ('supplier','company_id'), ('supplier','company_code'), ('hiredvehicleidtype','idtype_sup'),
    ('hiredvehicleidtype','idtype_com'), ('ownership_type','type_code'), ('wheel_position','position_code')
) ORDER BY table_name, column_name;
SELECT conrelid::regclass AS relation, conname FROM pg_constraint
WHERE connamespace = 'public'::regnamespace AND NOT convalidated;
-- Old installations may lack the columns below. Stop and review such differences.
SELECT count(*) AS unresolved_suppliers
FROM public.supplier s LEFT JOIN public.company c
  ON c.company_id = s.company_id AND c.company_code = s.company_code
WHERE c.company_id IS NULL;
SELECT count(*) AS company_count FROM public.company;
SELECT count(*) AS vehicles FROM public.vehicle;
SELECT count(*) AS cost_entries, sum(amount) AS total_cost FROM public.vehicle_operating_cost;
COMMIT;
