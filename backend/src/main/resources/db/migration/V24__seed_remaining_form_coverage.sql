-- Remaining seed coverage after V23: form -14 (recurring defects),
-- work-order parts and flight crew must also show sample data for every
-- helicopter / work order / flight, not only the first records.
-- All inserts are guarded so the migration only fills gaps.

-- 1. A form -14 recurring-defect record for every asset that has none,
--    linked to that asset's first defect.
INSERT INTO recurring_defects (defect_id, asset_id, ata_chapter, failure_mode,
                               occurrence_count, flight_segments_window,
                               is_recurring, status, created_date)
SELECT d.id, a.id, d.ata_chapter, d.title, 3, 15, TRUE, 'OPEN', DATE '2026-11-20'
FROM assets a
JOIN defects d ON d.id = (SELECT MIN(d2.id) FROM defects d2 WHERE d2.asset_id = a.id)
WHERE NOT EXISTS (SELECT 1 FROM recurring_defects r WHERE r.asset_id = a.id);

-- 2. A parts line for every work order that has none, using one installed
--    part of the work order's helicopter.
INSERT INTO work_order_parts (work_order_id, part_removed_id, part_installed_id,
                              part_number, quantity, batch_number, release_cert)
SELECT w.id, NULL, p.id, p.part_number, 1, 'SEED-BATCH', 'CERT-SEED-' || w.id
FROM work_orders w
JOIN parts p ON p.id = (SELECT MIN(p2.id) FROM parts p2
                        JOIN assemblies asm ON asm.id = p2.assembly_id
                        WHERE asm.asset_id = w.asset_id)
WHERE NOT EXISTS (SELECT 1 FROM work_order_parts x WHERE x.work_order_id = w.id);

-- 3. Pilot and co-pilot for every flight record that has no crew.
INSERT INTO flight_crew (flight_record_id, role, name)
SELECT f.id, 'PILOT', 'Sample Pilot'
FROM flight_records f
WHERE NOT EXISTS (SELECT 1 FROM flight_crew c WHERE c.flight_record_id = f.id);

INSERT INTO flight_crew (flight_record_id, role, name)
SELECT f.id, 'CO_PILOT', 'Sample Co-Pilot'
FROM flight_records f
WHERE NOT EXISTS (SELECT 1 FROM flight_crew c
                  WHERE c.flight_record_id = f.id AND c.role = 'CO_PILOT');
