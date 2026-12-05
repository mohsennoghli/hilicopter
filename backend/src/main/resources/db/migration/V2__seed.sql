-- Seed data, milestone 1: one airworthy UH-60 and one grounded donor.

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-001', 'UH-60', 'UH-60', '90-00234', 'N60HM', 'AIRWORTHY', 1240.5, 850, 850, DATE '2027-01-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-002', 'UH-60', 'UH-60', '90-00241', 'N61HM', 'GROUNDED', 2100.0, 1400, 1400, NULL);

-- Assemblies for HELI-001 (configuration tree: asset -> major assembly)
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), NULL, 'Airframe', 'MAJOR_ASSEMBLY', 'Fuselage', 'ASM-AIR-001');
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM assemblies WHERE code = 'ASM-AIR-001'),
        'Engine T700', 'MAJOR_ASSEMBLY', 'Engine bay', 'ASM-ENG-001');
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM assemblies WHERE code = 'ASM-AIR-001'),
        'Main Rotor Head', 'MAJOR_ASSEMBLY', 'Top of mast', 'ASM-MRH-001');
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM assemblies WHERE code = 'ASM-AIR-001'),
        'Tail Rotor', 'MAJOR_ASSEMBLY', 'Tail boom', 'ASM-TR-001');

-- Donor assembly for HELI-002 (holds the cannibalized pump)
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), NULL, 'Airframe', 'MAJOR_ASSEMBLY', 'Fuselage', 'ASM-AIR-002');

-- Parts on HELI-001
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status, tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles, life_limit_date, is_life_limited, release_cert_number, installed_date, hours_at_install, cycles_at_install, ad_sb_status)
VALUES ((SELECT id FROM assemblies WHERE code = 'ASM-MRH-001'), '70150-09100', 'B-7711', 'Main Rotor Blade', 'Sikorsky', 'INSTALLED', 1240.5, 850, 1240.5, 3000, NULL, NULL, TRUE, 'EASA-2024-1188', DATE '2024-03-10', 0, 0, 'COMPLIED');
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status, tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles, life_limit_date, is_life_limited, release_cert_number, installed_date, hours_at_install, cycles_at_install, ad_sb_status)
VALUES ((SELECT id FROM assemblies WHERE code = 'ASM-MRH-001'), '70150-09210', 'PCB-2210', 'Pitch-Change Bearing', 'Sikorsky', 'INSTALLED', 800.0, 540, 800.0, 1500, NULL, NULL, TRUE, 'EASA-2024-1190', DATE '2024-06-02', 440.5, 310, 'COMPLIED');
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status, tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles, life_limit_date, is_life_limited, release_cert_number, installed_date, hours_at_install, cycles_at_install, ad_sb_status)
VALUES ((SELECT id FROM assemblies WHERE code = 'ASM-ENG-001'), '1-080-520-01', 'FC-9901', 'Fuel Control Unit', 'GE Aviation', 'INSTALLED', 1240.5, 850, 500.0, NULL, NULL, NULL, FALSE, 'FAA-2024-5521', DATE '2024-03-10', 0, 0, 'COMPLIED');

-- Donor part on HELI-002 (hydraulic pump to be cannibalized)
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status, tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles, life_limit_date, is_life_limited, release_cert_number, installed_date, hours_at_install, cycles_at_install, ad_sb_status)
VALUES ((SELECT id FROM assemblies WHERE code = 'ASM-AIR-002'), '70351-09100', 'HP-4455', 'Hydraulic Pump', 'Sikorsky', 'INSTALLED', 2100.0, 1400, 900.0, NULL, NULL, NULL, FALSE, 'EASA-2023-0871', DATE '2023-05-18', 0, 0, 'COMPLIED');

-- Activity card (-16 source) and program (-16)
INSERT INTO activity_cards (task_number, ata_chapter, title, description, reference, est_man_hours, source, created_date)
VALUES ('29-011', '29', '100-hr Hydraulic System Inspection', 'Inspect hydraulic pumps, lines and reservoirs for leaks and wear.', 'AMM 29-00-00', 4.0, 'AMP', DATE '2026-12-05');

INSERT INTO programs (asset_id, activity_card_id, title, interval_hours, interval_cycles, interval_days, last_done_hours, last_done_date, next_due_hours, next_due_date, status)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM activity_cards WHERE task_number = '29-011'),
        '100-hr Hydraulic System Inspection', 100, NULL, NULL, 1200.0, DATE '2026-11-20', 1300.0, DATE '2026-12-28', 'ACTIVE');

-- Inspection (-18): 25-hr check
INSERT INTO inspections (asset_id, title, description, interval_hours, interval_days, last_done_date, next_due_date, status)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), '25-hr Special Inspection', 'Special inspection not done during scheduled inspections: hydraulic and rotor checks.', 25, NULL, DATE '2026-12-01', DATE '2026-12-20', 'ACTIVE');

-- Modification (-5): erosion strip on the main rotor blade
INSERT INTO modifications (asset_id, modification_number, title, description, mwo_reference, compliance_status, applied_date)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), 'MOD-2026-001', 'Main rotor blade erosion strip', 'Erosion strip fitted to the main rotor blades to protect the leading edge.', 'MWO-2026-014', 'APPLIED', DATE '2026-01-20');

-- Work order WO-0001 (DA 2407 work order), opened from the pilot defect
INSERT INTO work_orders (wo_number, asset_id, type, priority, status, source, station, planned_start, planned_finish, est_hours, actual_hours, opened_date, closed_date, crs_by, crs_date)
VALUES ('WO-0001', (SELECT id FROM assets WHERE code = 'HELI-001'), 'UNSCHEDULED', 'URGENT', 'IN_PROGRESS', 'PILOT_DEFECT', 'Main Hangar', TIMESTAMP '2026-12-05 08:00:00', TIMESTAMP '2026-12-06 17:00:00', 8.0, NULL, DATE '2026-12-05', NULL, NULL, NULL);

INSERT INTO work_order_task_lines (work_order_id, activity_card_id, sequence, task_number, ata_chapter, description, reference, est_man_hours, status)
VALUES ((SELECT id FROM work_orders WHERE wo_number = 'WO-0001'),
        (SELECT id FROM activity_cards WHERE task_number = '29-011'),
        1, '29-011', '29', 'Inspect hydraulic pump for leak and replace if required.', 'AMM 29-00-00', 4.0, 'IN_PROGRESS');

-- Defect (-13): hydraulic pump leak, ATA 29, diagonal symbol, linked to WO-0001
INSERT INTO defects (asset_id, part_id, title, description, ata_chapter, status_symbol, status, reported_by, flight_hours_at_report, flight_cycles_at_report, reported_date, work_order_id)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM parts WHERE serial_number = 'HP-4455'),
        'Hydraulic pump leak', 'Hydraulic fluid leak observed at pump housing during pre-flight inspection.', '29', 'DIAGONAL', 'OPEN', 'Pilot', 1240.5, 850, DATE '2026-12-05',
        (SELECT id FROM work_orders WHERE wo_number = 'WO-0001'));

-- Recurring defect (-14): same failure mode 3 times within 15 flight segments
INSERT INTO recurring_defects (defect_id, asset_id, ata_chapter, failure_mode, occurrence_count, flight_segments_window, is_recurring, status, created_date)
VALUES ((SELECT id FROM defects WHERE title = 'Hydraulic pump leak'),
        (SELECT id FROM assets WHERE code = 'HELI-001'),
        '29', 'Hydraulic pump leak', 3, 15, TRUE, 'OPEN', DATE '2026-12-05');

-- Logbook entries (two)
INSERT INTO logbook_entries (asset_id, entry_date, entry_type, description, flight_hours, flight_cycles, crs_reference, created_by)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), DATE '2026-12-04', 'FLIGHT', 'Training flight, 1.5 hours, no discrepancies.', 1.5, 1, NULL, 'Pilot');
INSERT INTO logbook_entries (asset_id, entry_date, entry_type, description, flight_hours, flight_cycles, crs_reference, created_by)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), DATE '2026-12-05', 'DEFECT', 'Hydraulic pump leak reported, diagonal symbol, WO-0001 opened.', 1240.5, 850, 'WO-0001', 'Pilot');

-- Historical record (back-to-birth): phase completion
INSERT INTO historical_records (asset_id, part_id, record_type, event_date, description, hours_at_event, cycles_at_event, reference)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), NULL, 'PHASE_COMPLETION', DATE '2026-11-20', 'Phase inspection completed, 1200-hour phase.', 1200.0, 820, 'WO-0000');

-- Cannibalization: serviceable pump from donor HELI-002 to HELI-001
INSERT INTO cannibalizations (donor_asset_id, receiving_asset_id, part_id, cannibalization_number, reason, authorization_by, authorized_date, status, removed_date, installed_date)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'),
        (SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM parts WHERE serial_number = 'HP-4455'),
        'CANN-0001', 'Hydraulic pump required for HELI-001, no spare in stock; donor HELI-002 grounded.', 'Maintenance Manager', DATE '2026-12-05', 'AUTHORIZED', NULL, NULL);

-- Carry forward: open fault carried forward
INSERT INTO carry_forwards (defect_id, asset_id, reason, carried_from_date, status_symbol, status, created_date)
VALUES ((SELECT id FROM defects WHERE title = 'Hydraulic pump leak'),
        (SELECT id FROM assets WHERE code = 'HELI-001'),
        'Repair deferred pending replacement pump installation under WO-0001.', DATE '2026-12-05', 'DIAGONAL', 'OPEN', DATE '2026-12-05');
