-- Seed coverage: every helicopter and every main form section must show
-- sample data, not only HELI-001/HELI-002. All inserts are guarded so the
-- migration only fills gaps and never duplicates existing records.

-- 1. Assembly tree for assets that have none.
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
SELECT a.id, NULL, 'Airframe', 'MAJOR_ASSEMBLY', 'Fuselage', 'ASM-' || a.code || '-AIR'
FROM assets a
WHERE NOT EXISTS (SELECT 1 FROM assemblies x WHERE x.asset_id = a.id);

INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
SELECT a.id, root.id, 'Engine', 'MAJOR_ASSEMBLY', 'Engine bay', 'ASM-' || a.code || '-ENG'
FROM assets a
JOIN assemblies root ON root.asset_id = a.id AND root.code = 'ASM-' || a.code || '-AIR'
WHERE NOT EXISTS (SELECT 1 FROM assemblies x WHERE x.code = 'ASM-' || a.code || '-ENG');

INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
SELECT a.id, root.id, 'Main Rotor Head', 'MAJOR_ASSEMBLY', 'Top of mast', 'ASM-' || a.code || '-MRH'
FROM assets a
JOIN assemblies root ON root.asset_id = a.id AND root.code = 'ASM-' || a.code || '-AIR'
WHERE NOT EXISTS (SELECT 1 FROM assemblies x WHERE x.code = 'ASM-' || a.code || '-MRH');

INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
SELECT a.id, root.id, 'Avionics Bay', 'SUB_ASSEMBLY', 'Nose compartment', 'ASM-' || a.code || '-AVI'
FROM assets a
JOIN assemblies root ON root.asset_id = a.id AND root.code = 'ASM-' || a.code || '-AIR'
WHERE NOT EXISTS (SELECT 1 FROM assemblies x WHERE x.code = 'ASM-' || a.code || '-AVI');

-- 2. One serialized, life-limited part on each seeded child assembly.
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status,
                   tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles,
                   life_limit_date, is_life_limited, release_cert_number, installed_date,
                   hours_at_install, cycles_at_install, ad_sb_status)
SELECT asm.id, 'ENG-1000', 'SN-' || a.code || '-ENG', 'Engine Module', 'Sample Manufacturer',
       'INSTALLED', a.total_hours, a.total_cycles, 0, 5000, 3000, DATE '2030-12-31', TRUE,
       'CERT-' || a.code || '-ENG', DATE '2026-01-15', a.total_hours, a.total_cycles, 'COMPLIED'
FROM assets a
JOIN assemblies asm ON asm.asset_id = a.id AND asm.code = 'ASM-' || a.code || '-ENG'
WHERE NOT EXISTS (SELECT 1 FROM parts p WHERE p.serial_number = 'SN-' || a.code || '-ENG');

INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status,
                   tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles,
                   life_limit_date, is_life_limited, release_cert_number, installed_date,
                   hours_at_install, cycles_at_install, ad_sb_status)
SELECT asm.id, 'MRB-2000', 'SN-' || a.code || '-MRB', 'Main Rotor Blade', 'Sample Manufacturer',
       'INSTALLED', a.total_hours, a.total_cycles, 0, 3500, 2500, DATE '2030-12-31', TRUE,
       'CERT-' || a.code || '-MRB', DATE '2026-01-15', a.total_hours, a.total_cycles, 'COMPLIED'
FROM assets a
JOIN assemblies asm ON asm.asset_id = a.id AND asm.code = 'ASM-' || a.code || '-MRH'
WHERE NOT EXISTS (SELECT 1 FROM parts p WHERE p.serial_number = 'SN-' || a.code || '-MRB');

INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status,
                   tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles,
                   life_limit_date, is_life_limited, release_cert_number, installed_date,
                   hours_at_install, cycles_at_install, ad_sb_status)
SELECT asm.id, 'AVI-3000', 'SN-' || a.code || '-AVI', 'Avionics Control Unit', 'Sample Manufacturer',
       'INSTALLED', a.total_hours, a.total_cycles, 0, 6000, 4000, DATE '2031-12-31', TRUE,
       'CERT-' || a.code || '-AVI', DATE '2026-01-15', a.total_hours, a.total_cycles, 'COMPLIED'
FROM assets a
JOIN assemblies asm ON asm.asset_id = a.id AND asm.code = 'ASM-' || a.code || '-AVI'
WHERE NOT EXISTS (SELECT 1 FROM parts p WHERE p.serial_number = 'SN-' || a.code || '-AVI');

-- 3. A -16 program for assets that have none.
INSERT INTO programs (asset_id, activity_card_id, title, interval_hours, interval_cycles,
                      interval_days, last_done_hours, last_done_date, next_due_hours,
                      next_due_date, status, visit_type)
SELECT a.id, (SELECT MIN(id) FROM activity_cards), '100-hour periodic inspection',
       100, NULL, NULL, a.total_hours, DATE '2026-11-01', a.total_hours + 100,
       DATE '2027-02-01', 'ACTIVE', 'OTHER'
FROM assets a
WHERE NOT EXISTS (SELECT 1 FROM programs p WHERE p.asset_id = a.id);

-- 4. A -5 modification record for every asset that has none.
INSERT INTO modifications (asset_id, part_id, modification_number, title, description,
                           mwo_reference, compliance_status, applied_date)
SELECT a.id,
       (SELECT MIN(p.id) FROM parts p JOIN assemblies asm ON asm.id = p.assembly_id WHERE asm.asset_id = a.id),
       'MOD-' || a.code,
       'Sample modification record',
       'Seeded modification record so form -5 is not empty for this helicopter.',
       'MWO-' || a.code,
       'APPLIED',
       DATE '2026-10-15'
FROM assets a
WHERE NOT EXISTS (SELECT 1 FROM modifications m WHERE m.asset_id = a.id);

-- 5. An AD/SB directive record for every asset that has none.
INSERT INTO ad_sb_records (asset_id, part_id, reference_number, title, type,
                           applicability, due_date, status)
SELECT a.id,
       (SELECT MIN(p.id) FROM parts p JOIN assemblies asm ON asm.id = p.assembly_id WHERE asm.asset_id = a.id),
       'SB-' || a.code,
       'Sample service bulletin compliance',
       'SB',
       a.type,
       DATE '2027-03-31',
       'APPLICABLE'
FROM assets a
WHERE NOT EXISTS (SELECT 1 FROM ad_sb_records d WHERE d.asset_id = a.id);

-- 6. A life-extension record for one part of every asset that has none.
INSERT INTO life_extensions (part_id, previous_limit_hours, previous_limit_cycles,
                             previous_limit_date, new_limit_hours, new_limit_cycles,
                             new_limit_date, reason, basis, authority, authority_reference,
                             approved_by, approved_date, effective_date, status)
SELECT p.id, p.life_limit_hours, p.life_limit_cycles, p.life_limit_date,
       COALESCE(p.life_limit_hours, 5000) + 500,
       COALESCE(p.life_limit_cycles, 3000) + 250,
       DATE '2031-12-31',
       'Seeded life extension record.',
       'ENGINEERING_ORDER',
       'Sample Authority',
       'EO-' || a.code,
       'Sample Approver',
       DATE '2026-09-01',
       DATE '2026-09-15',
       'APPROVED'
FROM assets a
JOIN assemblies asm ON asm.asset_id = a.id
JOIN parts p ON p.assembly_id = asm.id
WHERE p.id = (SELECT MIN(p2.id) FROM parts p2
              JOIN assemblies asm2 ON asm2.id = p2.assembly_id
              WHERE asm2.asset_id = a.id)
  AND NOT EXISTS (SELECT 1 FROM life_extensions le
                  JOIN parts p3 ON p3.id = le.part_id
                  JOIN assemblies asm3 ON asm3.id = p3.assembly_id
                  WHERE asm3.asset_id = a.id);

-- 7. A completed historical cannibalization for every asset as receiver
--    (and therefore also as donor of the next asset in code order).
INSERT INTO cannibalizations (donor_asset_id, receiving_asset_id, part_id,
                              cannibalization_number, reason, authorization_by,
                              authorized_date, status, removed_date, installed_date,
                              donor_assembly_name)
SELECT donor.id, receiver.id,
       (SELECT MIN(p.id) FROM parts p
        JOIN assemblies asm ON asm.id = p.assembly_id
        WHERE asm.asset_id = receiver.id),
       'CANN-SEED-' || receiver.code,
       'Seeded completed cannibalization record.',
       'Sample Supervisor',
       DATE '2026-08-01',
       'COMPLETED',
       DATE '2026-08-02',
       DATE '2026-08-03',
       'Avionics Bay'
FROM (
    SELECT id, code,
           LAG(id) OVER (ORDER BY code) AS donor_id,
           FIRST_VALUE(id) OVER (ORDER BY code DESC) AS last_id
    FROM assets
) receiver
JOIN assets donor ON donor.id = COALESCE(receiver.donor_id, receiver.last_id)
WHERE NOT EXISTS (SELECT 1 FROM cannibalizations c
                  WHERE c.cannibalization_number = 'CANN-SEED-' || receiver.code);

-- 8. A closed historical carry-forward record for every asset that has none.
INSERT INTO carry_forwards (defect_id, asset_id, reason, carried_from_date,
                            status_symbol, status, created_date)
SELECT (SELECT MIN(d.id) FROM defects d WHERE d.asset_id = a.id),
       a.id,
       'Seeded historical carry-forward record.',
       DATE '2026-07-01',
       'DIAGONAL',
       'CLOSED',
       DATE '2026-07-01'
FROM assets a
WHERE EXISTS (SELECT 1 FROM defects d WHERE d.asset_id = a.id)
  AND NOT EXISTS (SELECT 1 FROM carry_forwards cf WHERE cf.asset_id = a.id);

-- 9. Related action and TI finding for every defect that has none.
INSERT INTO related_actions (defect_id, line_no, sta_symbol, related_action_text,
                             action_text, performer_pid, category, mmh,
                             sta_initialled, satisfactory)
SELECT d.id, 1, d.status_symbol,
       'Inspect and troubleshoot reported fault.',
       'Seeded related action record.',
       'SEED-CREW', 'F', 1.0, TRUE, TRUE
FROM defects d
WHERE NOT EXISTS (SELECT 1 FROM related_actions r WHERE r.defect_id = d.id);

INSERT INTO ti_findings (defect_id, organization, type_inspection, inspection_context,
                         findings, ti_pid, ti_man_hours, insp_ok)
SELECT d.id, 'Sample Organization', 'Visual inspection', 'IN_PROCESS_FINAL',
       'Seeded TI finding record.', 'SEED-TI', 0.5, TRUE
FROM defects d
WHERE NOT EXISTS (SELECT 1 FROM ti_findings t WHERE t.defect_id = d.id);

-- 10. Task line and test record for every work order that has none.
INSERT INTO work_order_task_lines (work_order_id, activity_card_id, sequence, task_number,
                                   ata_chapter, description, reference, est_man_hours, status)
SELECT w.id, (SELECT MIN(id) FROM activity_cards), 1, 'SEED-TASK', '05',
       'Seeded work-order task line.', 'SEED-REF', 2.0,
       CASE WHEN w.status IN ('COMPLETED', 'VERIFIED') THEN 'COMPLETED' ELSE 'PENDING' END
FROM work_orders w
WHERE NOT EXISTS (SELECT 1 FROM work_order_task_lines t WHERE t.work_order_id = w.id);

INSERT INTO test_records (work_order_id, defect_id, test_type, performed_by, tested_by,
                          inspector, result, remarks, test_date)
SELECT w.id,
       (SELECT MIN(d.id) FROM defects d WHERE d.work_order_id = w.id),
       'OPERATIONAL_CHECK',
       'SEED-CREW', 'SEED-CREW', 'SEED-TI', 'PASS',
       'Seeded operational check record.',
       DATE '2026-11-15'
FROM work_orders w
WHERE NOT EXISTS (SELECT 1 FROM test_records t WHERE t.work_order_id = w.id);
