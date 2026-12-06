-- V15: sample data for the forms that were empty (2026-12-06).
-- INSERTs only; V1-V14 are NOT rewritten and no existing seed row is
-- changed. Every value follows the domain rules in the training manual
-- section 2 and the analytical docs (NET-LOG-18-01 / NET-LOG-MNT-01):
-- status symbols X / CIRCLED_X / DASH / DIAGONAL, CHECK-constrained
-- statuses, unique numbers that do not collide with earlier seeds
-- (WO-0001, MOD-2026-001, CANN-0001, SOF-2026-011, AD 2026-08-03),
-- foreign keys resolved by subselect on unique codes, dates in 2026.
-- NOT seeded here on purpose: activity cards and the standard-failure
-- catalog. Those two are being extracted right now from the real US
-- Army TM documents (TM -23P / TM -PM) by a separate agent and will be
-- seeded from that real data afterwards; inventing generic ones here
-- would duplicate and conflict with them.
-- Plain portable SQL: runs on PostgreSQL and H2 (no SERIAL, no ::
-- casts, no ON CONFLICT, no dollar-quoting).

-- 1. References (References page) — maintenance documents the
--    inspection items point to. file_content is a short Base64 text
--    summary placeholder (the upload path stores real PDF bytes).
INSERT INTO inspection_references (reference_code, file_name, file_summary, file_content, file_content_type)
VALUES ('REF-214-29', 'TM-214A-29.pdf', 'Bell 214A Maintenance Manual, Chapter 29 - Hydraulic Power.', 'QmVsbCAyMTRBIE1haW50ZW5hbmNlIE1hbnVhbCwgQ2hhcHRlciAyOSAtIEh5ZHJhdWxpYyBQb3dlci4gUmVmZXJlbmNlIHN1bW1hcnkgZm9yIGluc3BlY3Rpb24gaXRlbXMu', 'application/pdf');
INSERT INTO inspection_references (reference_code, file_name, file_summary, file_content, file_content_type)
VALUES ('REF-214-62', 'TM-214A-62.pdf', 'Bell 214A Maintenance Manual, Chapter 62 - Main Rotor.', 'QmVsbCAyMTRBIE1haW50ZW5hbmNlIE1hbnVhbCwgQ2hhcHRlciA2MiAtIE1haW4gUm90b3IuIFJlZmVyZW5jZSBzdW1tYXJ5IGZvciBpbnNwZWN0aW9uIGl0ZW1zLg==', 'application/pdf');
INSERT INTO inspection_references (reference_code, file_name, file_summary, file_content, file_content_type)
VALUES ('REF-SB-214-05', 'SB-214-2026-05.pdf', 'Bell Service Bulletin SB-214-2026-05 - Hydraulic servo inspection.', 'QmVsbCBTZXJ2aWNlIEJ1bGxldGluIFNCLTIxNC0yMDI2LTA1IC0gSHlkcmF1bGljIHNlcnZvIGluc3BlY3Rpb24uIFJlZmVyZW5jZSBzdW1tYXJ5Lg==', 'application/pdf');

-- 2. Assemblies (detail page configuration tree) — an avionics bay on
--    HELI-001 and a hydraulic system on HELI-002, holding the new parts.
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM assemblies WHERE code = 'ASM-AIR-001'),
        'Avionics Bay', 'SUB_ASSEMBLY', 'Nose compartment', 'ASM-AV-001');
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'),
        (SELECT id FROM assemblies WHERE code = 'ASM-AIR-002'),
        'Hydraulic System', 'SUB_ASSEMBLY', 'Center fuselage', 'ASM-HYD-002');

-- 3. Parts (Parts & Remaining Life) — VHF radio, hydraulic servo and a
--    life-limited tail rotor blade.
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status, tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles, life_limit_date, is_life_limited, release_cert_number, installed_date, hours_at_install, cycles_at_install, ad_sb_status)
VALUES ((SELECT id FROM assemblies WHERE code = 'ASM-AV-001'), '011-010-01', 'VHF-1001', 'VHF Radio', 'Collins', 'INSTALLED', 1240.5, 850, 1240.5, NULL, NULL, NULL, FALSE, 'FAA-2026-1001', DATE '2026-12-03', 1240.5, 850, 'COMPLIED');
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status, tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles, life_limit_date, is_life_limited, release_cert_number, installed_date, hours_at_install, cycles_at_install, ad_sb_status)
VALUES ((SELECT id FROM assemblies WHERE code = 'ASM-HYD-002'), '70351-09200', 'HS-2201', 'Hydraulic Servo', 'Sikorsky', 'INSTALLED', 2100.0, 1400, 900.0, NULL, NULL, NULL, FALSE, 'EASA-2023-0872', DATE '2023-05-18', 0, 0, 'COMPLIED');
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status, tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles, life_limit_date, is_life_limited, release_cert_number, installed_date, hours_at_install, cycles_at_install, ad_sb_status)
VALUES ((SELECT id FROM assemblies WHERE code = 'ASM-TR-001'), '70150-09300', 'TRB-3301', 'Tail Rotor Blade', 'Sikorsky', 'INSTALLED', 1240.5, 850, 1240.5, 2500, NULL, NULL, TRUE, 'EASA-2024-1192', DATE '2024-03-10', 0, 0, 'COMPLIED');

-- 4. Inspection items (Inspection Items master) — the -18 items the
--    inspections below are chosen from.
INSERT INTO inspection_items (description, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Hydraulic pump leak check', 'REF-214-29', 25, NULL, NULL, NULL, NULL);
INSERT INTO inspection_items (description, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Main rotor blade erosion strip inspection', 'REF-214-62', NULL, 14, NULL, NULL, NULL);
INSERT INTO inspection_items (description, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Tail rotor drive shaft inspection', 'REF-214-62', 50, NULL, NULL, NULL, NULL);
INSERT INTO inspection_items (description, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Engine oil filter inspection', 'REF-214-29', 100, NULL, NULL, NULL, NULL);
INSERT INTO inspection_items (description, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Airframe corrosion inspection', 'REF-214-62', NULL, NULL, NULL, 6, NULL);

-- 5. Inspection templates (Inspection Templates master) — one row per
--    (model, item). Bell 214A takes the full set; AH-1J takes two items
--    with the reference left NULL (inherits the item default) and the
--    tail-rotor frequency overridden from 50 h to 25 h.
INSERT INTO inspection_templates (helicopter_model, item_inspection_id, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Bell 214A', (SELECT id FROM inspection_items WHERE description = 'Hydraulic pump leak check'), 'REF-214-29', 25, NULL, NULL, NULL, NULL);
INSERT INTO inspection_templates (helicopter_model, item_inspection_id, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Bell 214A', (SELECT id FROM inspection_items WHERE description = 'Main rotor blade erosion strip inspection'), 'REF-214-62', NULL, 14, NULL, NULL, NULL);
INSERT INTO inspection_templates (helicopter_model, item_inspection_id, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Bell 214A', (SELECT id FROM inspection_items WHERE description = 'Tail rotor drive shaft inspection'), 'REF-214-62', 50, NULL, NULL, NULL, NULL);
INSERT INTO inspection_templates (helicopter_model, item_inspection_id, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Bell 214A', (SELECT id FROM inspection_items WHERE description = 'Engine oil filter inspection'), 'REF-214-29', 100, NULL, NULL, NULL, NULL);
INSERT INTO inspection_templates (helicopter_model, item_inspection_id, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('Bell 214A', (SELECT id FROM inspection_items WHERE description = 'Airframe corrosion inspection'), 'REF-214-62', NULL, NULL, NULL, 6, NULL);
INSERT INTO inspection_templates (helicopter_model, item_inspection_id, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('AH-1J', (SELECT id FROM inspection_items WHERE description = 'Hydraulic pump leak check'), NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO inspection_templates (helicopter_model, item_inspection_id, reference_code, frequency_hours, frequency_days, frequency_week, frequency_month, frequency_year)
VALUES ('AH-1J', (SELECT id FROM inspection_items WHERE description = 'Tail rotor drive shaft inspection'), NULL, 25, NULL, NULL, NULL, NULL);

-- 6. Special inspections, form -18 (Log Book, Special Inspections).
--    Twin-engine HELI-002 rows carry the engine serial (required for
--    twin-engine inspections). The tail-rotor row on HELI-002 is DUE
--    today, so opening that aircraft runs the due-transfer engine once
--    and moves it to form -13 as a Red X defect, as designed.
INSERT INTO inspections (asset_id, title, description, interval_hours, interval_days, last_done_date, next_due_date, status, reference_code, frequency_month, next_due_hours, engine_serial, item_inspection_code, visit_type, last_done_hours)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), 'Hydraulic pump leak check (25-hr)', 'Hydraulic pump, lines and reservoir checked for leaks, per the reference manual.', 25, NULL, DATE '2026-12-01', DATE '2026-12-20', 'ACTIVE', 'REF-214-29', NULL, 1265.5, NULL, (SELECT id FROM inspection_items WHERE description = 'Hydraulic pump leak check'), 'OTHER', 1240.5);
INSERT INTO inspections (asset_id, title, description, interval_hours, interval_days, last_done_date, next_due_date, status, reference_code, frequency_month, next_due_hours, engine_serial, item_inspection_code, visit_type, last_done_hours)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), 'Main rotor blade erosion strip inspection (14-day)', 'Erosion strip on the main rotor blades checked for wear and bonding.', NULL, 14, DATE '2026-12-02', DATE '2026-12-16', 'ACTIVE', 'REF-214-62', NULL, NULL, NULL, (SELECT id FROM inspection_items WHERE description = 'Main rotor blade erosion strip inspection'), 'OTHER', NULL);
INSERT INTO inspections (asset_id, title, description, interval_hours, interval_days, last_done_date, next_due_date, status, reference_code, frequency_month, next_due_hours, engine_serial, item_inspection_code, visit_type, last_done_hours)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), 'Engine oil system inspection (SOF-2026-018)', 'Engine oil system inspection required by SOF-2026-018 (safety of flight).', NULL, 14, DATE '2026-12-06', DATE '2026-12-20', 'ACTIVE', NULL, NULL, NULL, '3-4567-E1', NULL, 'OTHER', NULL);
INSERT INTO inspections (asset_id, title, description, interval_hours, interval_days, last_done_date, next_due_date, status, reference_code, frequency_month, next_due_hours, engine_serial, item_inspection_code, visit_type, last_done_hours)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), 'Tail rotor drive shaft inspection (50-hr)', 'Tail rotor drive shaft, couplings and bearings inspected.', 50, NULL, DATE '2026-11-20', DATE '2026-12-06', 'DUE', NULL, NULL, 2100.0, '3-4567-E1', NULL, 'OTHER', 2050.0);
INSERT INTO inspections (asset_id, title, description, interval_hours, interval_days, last_done_date, next_due_date, status, reference_code, frequency_month, next_due_hours, engine_serial, item_inspection_code, visit_type, last_done_hours)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-003'), 'Airframe corrosion inspection (6-month)', 'Airframe structure inspected for corrosion, per the reference manual.', NULL, NULL, DATE '2026-06-15', DATE '2026-12-15', 'ACTIVE', NULL, 6, NULL, NULL, NULL, 'OTHER', NULL);
INSERT INTO inspections (asset_id, title, description, interval_hours, interval_days, last_done_date, next_due_date, status, reference_code, frequency_month, next_due_hours, engine_serial, item_inspection_code, visit_type, last_done_hours)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), 'Main rotor head bolt torque check (ASAM-2026-009)', 'Main rotor head bolts torque-checked per ASAM-2026-009.', 25, NULL, DATE '2026-12-02', DATE '2026-12-28', 'ACTIVE', 'REF-214-62', NULL, 1265.5, NULL, NULL, 'OTHER', 1240.5);

-- 7. Programs, form -16 (Log Book, Maintenance Programs) for HELI-002
--    and HELI-003, from the existing activity cards (no new cards here).
INSERT INTO programs (asset_id, activity_card_id, title, interval_hours, interval_cycles, interval_days, last_done_hours, last_done_date, next_due_hours, next_due_date, status, visit_type)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'),
        (SELECT id FROM activity_cards WHERE task_number = '05-011'),
        '50-hr Scheduled Inspection', 50, NULL, NULL, 2050.0, DATE '2026-11-25', 2100.0, NULL, 'ACTIVE', 'OTHER');
INSERT INTO programs (asset_id, activity_card_id, title, interval_hours, interval_cycles, interval_days, last_done_hours, last_done_date, next_due_hours, next_due_date, status, visit_type)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'),
        (SELECT id FROM activity_cards WHERE task_number = '62-011'),
        'Main Rotor Track and Balance', 100, NULL, NULL, 2000.0, DATE '2026-11-10', 2100.0, NULL, 'ACTIVE', 'OTHER');
INSERT INTO programs (asset_id, activity_card_id, title, interval_hours, interval_cycles, interval_days, last_done_hours, last_done_date, next_due_hours, next_due_date, status, visit_type)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-003'),
        (SELECT id FROM activity_cards WHERE task_number = '05-011'),
        '50-hr Scheduled Inspection', 50, NULL, NULL, 3004.8, DATE '2026-11-28', 3054.8, NULL, 'ACTIVE', 'OTHER');

-- 8. Flight records, form 12-2408 (Log Book, Flight Records) for
--    HELI-001: one open day and one closed day, with crew.
INSERT INTO flight_records (asset_id, flight_date, tail_number, serial_number, model, organization, station, flight_hours, flight_minutes, landings, auto_rotations, hot_starts, status, engine1_serial, engine2_serial, engine1_hours, engine2_hours)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), DATE '2026-12-06', '6-4757', '6-4757', 'Bell 214A', 'Isfahan Air Base', 'Isfahan', 2, 0, 1, 0, 0, 'OPEN', '6-4757-E1', NULL, 1242.5, NULL);
INSERT INTO flight_records (asset_id, flight_date, tail_number, serial_number, model, organization, station, flight_hours, flight_minutes, landings, auto_rotations, hot_starts, status, engine1_serial, engine2_serial, engine1_hours, engine2_hours)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), DATE '2026-12-04', '6-4757', '6-4757', 'Bell 214A', 'Isfahan Air Base', 'Isfahan', 1, 30, 1, 0, 0, 'CLOSED', '6-4757-E1', NULL, 1240.5, NULL);
INSERT INTO flight_crew (flight_record_id, role, name)
VALUES ((SELECT id FROM flight_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-001') AND flight_date = DATE '2026-12-06'), 'PILOT', 'Capt. Ahmadi');
INSERT INTO flight_crew (flight_record_id, role, name)
VALUES ((SELECT id FROM flight_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-001') AND flight_date = DATE '2026-12-06'), 'CO_PILOT', 'Lt. Karimi');
INSERT INTO flight_crew (flight_record_id, role, name)
VALUES ((SELECT id FROM flight_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-001') AND flight_date = DATE '2026-12-06'), 'CREW_CHIEF', 'Sgt. Mohammadi');
INSERT INTO flight_crew (flight_record_id, role, name)
VALUES ((SELECT id FROM flight_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-001') AND flight_date = DATE '2026-12-04'), 'PILOT', 'Capt. Ahmadi');
INSERT INTO flight_crew (flight_record_id, role, name)
VALUES ((SELECT id FROM flight_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-001') AND flight_date = DATE '2026-12-04'), 'PASSENGER', 'Maj. Hosseini');

-- 9. Form -13 record for HELI-002 (V12 backfilled one only for HELI-001,
--    the only asset with defects then). HELI-002 gets its defects below.
INSERT INTO form_13_records (asset_id, status, opened_date, remarks)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), 'OPEN', DATE '2026-12-05', 'Opened with the first defect report on this aircraft (engine oil leak).');

-- 10. Work orders (2408): one completed (radio), one open AOG (engine
--     oil leak), one draft scheduled order.
INSERT INTO work_orders (wo_number, asset_id, type, priority, status, source, station, planned_start, planned_finish, est_hours, actual_hours, opened_date, closed_date, crs_by, crs_date, shop)
VALUES ('WO-0002', (SELECT id FROM assets WHERE code = 'HELI-001'), 'UNSCHEDULED', 'ROUTINE', 'COMPLETED', 'PILOT_DEFECT', 'Avionics Shop', TIMESTAMP '2026-12-02 09:00:00', TIMESTAMP '2026-12-03 12:00:00', 4.0, 3.5, DATE '2026-12-02', DATE '2026-12-03', 'TI Inspector', TIMESTAMP '2026-12-03 12:30:00', 'Avionics Shop');
INSERT INTO work_orders (wo_number, asset_id, type, priority, status, source, station, planned_start, planned_finish, est_hours, actual_hours, opened_date, closed_date, crs_by, crs_date, shop)
VALUES ('WO-0003', (SELECT id FROM assets WHERE code = 'HELI-002'), 'UNSCHEDULED', 'AOG', 'OPEN', 'PILOT_DEFECT', 'Main Hangar', TIMESTAMP '2026-12-06 08:00:00', TIMESTAMP '2026-12-07 17:00:00', 12.0, NULL, DATE '2026-12-05', NULL, NULL, NULL, 'Engine Shop');
INSERT INTO work_orders (wo_number, asset_id, type, priority, status, source, station, planned_start, planned_finish, est_hours, actual_hours, opened_date, closed_date, crs_by, crs_date, shop)
VALUES ('WO-0004', (SELECT id FROM assets WHERE code = 'HELI-001'), 'SCHEDULED', 'ROUTINE', 'DRAFT', 'SCHEDULED_PROGRAM', 'Main Hangar', TIMESTAMP '2026-12-10 08:00:00', TIMESTAMP '2026-12-10 16:00:00', 6.0, NULL, DATE '2026-12-06', NULL, NULL, NULL, NULL);

-- 11. Defects, form -13. New defects join the asset's open -13 record
--     (HELI-001 already has one from V12; HELI-002 got one in step 9).
--     The X defect grounds HELI-002, which is already GROUNDED; the
--     DASH defect on HELI-001 is IN_14 (deferred, step 12); the radio
--     defect is CLOSED via WO-0002.
INSERT INTO defects (asset_id, part_id, title, description, ata_chapter, status_symbol, status, reported_by, flight_hours_at_report, flight_cycles_at_report, reported_date, work_order_id, when_discovered, how_recognized, malfunction_effect, system_code, wuc, grounding, form_13_id, action_code, action_text, corrected_by, correcting_category, correcting_man_hours, corrected_date, ti_pid, ti_man_hours, insp_ok)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM parts WHERE serial_number = 'B-7711'),
        'Main rotor vibration', 'Vibration felt through the airframe during cruise flight; rotor track suspected.', '62', 'DIAGONAL', 'OPEN', 'Pilot', 1240.5, 850, DATE '2026-12-06', NULL, 'G', 'B', 3, 'H', '62-10', FALSE,
        (SELECT id FROM form_13_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-001') AND status = 'OPEN'),
        NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO defects (asset_id, part_id, title, description, ata_chapter, status_symbol, status, reported_by, flight_hours_at_report, flight_cycles_at_report, reported_date, work_order_id, when_discovered, how_recognized, malfunction_effect, system_code, wuc, grounding, form_13_id, action_code, action_text, corrected_by, correcting_category, correcting_man_hours, corrected_date, ti_pid, ti_man_hours, insp_ok)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        NULL,
        'Tail rotor chip detector indication', 'Chip detector light on after flight; metal particles found on the detector plug.', '64', 'DASH', 'IN_14', 'Pilot', 1238.0, 848, DATE '2026-12-04', NULL, 'G', 'C', 2, 'H', '64-20', FALSE,
        (SELECT id FROM form_13_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-001') AND status = 'OPEN'),
        NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO defects (asset_id, part_id, title, description, ata_chapter, status_symbol, status, reported_by, flight_hours_at_report, flight_cycles_at_report, reported_date, work_order_id, when_discovered, how_recognized, malfunction_effect, system_code, wuc, grounding, form_13_id, action_code, action_text, corrected_by, correcting_category, correcting_man_hours, corrected_date, ti_pid, ti_man_hours, insp_ok)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM parts WHERE serial_number = 'VHF-1001'),
        'VHF radio intermittent', 'VHF radio cuts out intermittently on transmission.', '23', 'DASH', 'CLOSED', 'Pilot', 1235.0, 845, DATE '2026-12-02',
        (SELECT id FROM work_orders WHERE wo_number = 'WO-0002'),
        'D', 'A', 2, 'E', '23-10', FALSE,
        (SELECT id FROM form_13_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-001') AND status = 'OPEN'),
        'A', 'Defective VHF radio removed and serviceable unit installed; operational check satisfactory.', 'Avionics Technician', 'F', 2.5, DATE '2026-12-03', 'TI-101', 0.5, TRUE);
INSERT INTO defects (asset_id, part_id, title, description, ata_chapter, status_symbol, status, reported_by, flight_hours_at_report, flight_cycles_at_report, reported_date, work_order_id, when_discovered, how_recognized, malfunction_effect, system_code, wuc, grounding, form_13_id, action_code, action_text, corrected_by, correcting_category, correcting_man_hours, corrected_date, ti_pid, ti_man_hours, insp_ok)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'),
        NULL,
        'Engine oil leak', 'Engine oil leak observed at the accessory gearbox; oil quantity dropping.', '72', 'X', 'OPEN', 'Pilot', 2100.0, 1400, DATE '2026-12-05',
        (SELECT id FROM work_orders WHERE wo_number = 'WO-0003'),
        'G', 'B', 5, 'E', '72-10', TRUE,
        (SELECT id FROM form_13_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-002') AND status = 'OPEN'),
        NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);
INSERT INTO defects (asset_id, part_id, title, description, ata_chapter, status_symbol, status, reported_by, flight_hours_at_report, flight_cycles_at_report, reported_date, work_order_id, when_discovered, how_recognized, malfunction_effect, system_code, wuc, grounding, form_13_id, action_code, action_text, corrected_by, correcting_category, correcting_man_hours, corrected_date, ti_pid, ti_man_hours, insp_ok)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'),
        (SELECT id FROM parts WHERE serial_number = 'HS-2201'),
        'Hydraulic servo slow response', 'Hydraulic servo responds slowly to control inputs.', '29', 'CIRCLED_X', 'OPEN', 'Pilot', 2100.0, 1400, DATE '2026-12-06', NULL, 'G', 'F', 4, 'H', '29-30', FALSE,
        (SELECT id FROM form_13_records WHERE asset_id = (SELECT id FROM assets WHERE code = 'HELI-002') AND status = 'OPEN'),
        NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL);

-- 12. Deferred fault, form -14-1: the chip-detector defect (DASH,
--     non-grounding) deferred with the three -14 dates.
INSERT INTO deferred_faults (defect_id, reason_for_delay, authorised_by, authorisation_date, re_enter_by_date, re_entered_fault_id, status, observed_date, transferred_date, return_date, transferred_by, reason_type)
VALUES ((SELECT id FROM defects WHERE title = 'Tail rotor chip detector indication'),
        'Chip detector indication requires gearbox oil analysis; laboratory result pending. Fault does not affect safe operation.',
        'Maintenance Manager', DATE '2026-12-05', DATE '2026-12-19', NULL, 'DEFERRED',
        DATE '2026-12-04', DATE '2026-12-05', DATE '2026-12-19', 'Maintenance Manager', 'FAULT');

-- 13. Recurring defect, form -14: first occurrence of the rotor
--     vibration (count 1, not recurring yet).
INSERT INTO recurring_defects (defect_id, asset_id, ata_chapter, failure_mode, occurrence_count, flight_segments_window, is_recurring, status, created_date)
VALUES ((SELECT id FROM defects WHERE title = 'Main rotor vibration'),
        (SELECT id FROM assets WHERE code = 'HELI-001'),
        '62', 'Main rotor vibration', 1, 15, FALSE, 'OPEN', DATE '2026-12-06');

-- 14. Test records, form -13-3: a PASS operational check for the radio
--     repair and a FAIL TI inspection for the oil leak. The TI inspector
--     differs from the repair worker in both rows.
INSERT INTO test_records (work_order_id, defect_id, test_type, performed_by, tested_by, inspector, result, remarks, test_date)
VALUES ((SELECT id FROM work_orders WHERE wo_number = 'WO-0002'),
        (SELECT id FROM defects WHERE title = 'VHF radio intermittent'),
        'OPERATIONAL_CHECK', 'Avionics Technician', 'Avionics Technician', 'TI Inspector', 'PASS', 'Operational check after radio replacement; all frequencies satisfactory.', DATE '2026-12-03');
INSERT INTO test_records (work_order_id, defect_id, test_type, performed_by, tested_by, inspector, result, remarks, test_date)
VALUES ((SELECT id FROM work_orders WHERE wo_number = 'WO-0003'),
        (SELECT id FROM defects WHERE title = 'Engine oil leak'),
        'TI_INSPECTION', 'Mechanic', 'Mechanic', 'TI Inspector', 'FAIL', 'Oil leak persists after seal replacement; further troubleshooting required.', DATE '2026-12-06');

-- 15. Life extensions: two REQUESTED rows (no part limit is changed —
--     only an APPROVED extension updates the part, via the service).
INSERT INTO life_extensions (part_id, previous_limit_hours, previous_limit_cycles, previous_limit_date, new_limit_hours, new_limit_cycles, new_limit_date, reason, basis, authority, authority_reference, approved_by, approved_date, effective_date, status)
VALUES ((SELECT id FROM parts WHERE serial_number = 'PCB-2210'),
        1500, NULL, NULL, 1800, NULL, NULL,
        'Bearing inspection shows remaining life; extension requested pending engineering order approval.',
        'ENGINEERING_ORDER', 'AMCOM Engineering Authority', 'EO-2026-052', NULL, NULL, NULL, 'REQUESTED');
INSERT INTO life_extensions (part_id, previous_limit_hours, previous_limit_cycles, previous_limit_date, new_limit_hours, new_limit_cycles, new_limit_date, reason, basis, authority, authority_reference, approved_by, approved_date, effective_date, status)
VALUES ((SELECT id FROM parts WHERE serial_number = 'TRB-3301'),
        2500, NULL, NULL, 2800, NULL, NULL,
        'Blade inspection satisfactory; life extension requested.',
        'ENGINEERING_ORDER', 'AMCOM Engineering Authority', 'EO-2026-055', NULL, NULL, NULL, 'REQUESTED');

-- 16. Work-order task lines (2408-13-2 work detail).
INSERT INTO work_order_task_lines (work_order_id, activity_card_id, sequence, task_number, ata_chapter, description, reference, est_man_hours, status)
VALUES ((SELECT id FROM work_orders WHERE wo_number = 'WO-0002'), NULL, 1, NULL, '23', 'Remove defective VHF radio.', 'AMM 23-10-00', 1.5, 'COMPLETED');
INSERT INTO work_order_task_lines (work_order_id, activity_card_id, sequence, task_number, ata_chapter, description, reference, est_man_hours, status)
VALUES ((SELECT id FROM work_orders WHERE wo_number = 'WO-0002'), NULL, 2, NULL, '23', 'Install serviceable VHF radio and carry out operational check.', 'AMM 23-10-00', 2.0, 'COMPLETED');
INSERT INTO work_order_task_lines (work_order_id, activity_card_id, sequence, task_number, ata_chapter, description, reference, est_man_hours, status)
VALUES ((SELECT id FROM work_orders WHERE wo_number = 'WO-0003'), NULL, 1, NULL, '72', 'Inspect engine oil system for leak source; replace seals as required.', 'AMM 72-00-00', 8.0, 'IN_PROGRESS');

-- 17. Work-order parts: the serviceable radio installed under WO-0002.
INSERT INTO work_order_parts (work_order_id, part_removed_id, part_installed_id, part_number, quantity, batch_number, release_cert)
VALUES ((SELECT id FROM work_orders WHERE wo_number = 'WO-0002'), NULL,
        (SELECT id FROM parts WHERE serial_number = 'VHF-1001'),
        '011-010-01', 1, NULL, 'FAA-2026-1001');

-- 18. Related actions, form -13-2 (one major fault per record).
INSERT INTO related_actions (defect_id, line_no, sta_symbol, related_action_text, action_text, performer_pid, category, mmh, sta_initialled, satisfactory)
VALUES ((SELECT id FROM defects WHERE title = 'VHF radio intermittent'), 1, 'DASH', 'Removed defective VHF radio.', 'Radio removed per AMM 23-10-00.', 'AV-201', 'F', 1.0, TRUE, TRUE);
INSERT INTO related_actions (defect_id, line_no, sta_symbol, related_action_text, action_text, performer_pid, category, mmh, sta_initialled, satisfactory)
VALUES ((SELECT id FROM defects WHERE title = 'VHF radio intermittent'), 2, 'DASH', 'Installed serviceable VHF radio VHF-1001.', 'Installed and operational check satisfactory.', 'AV-201', 'F', 1.5, TRUE, TRUE);
INSERT INTO related_actions (defect_id, line_no, sta_symbol, related_action_text, action_text, performer_pid, category, mmh, sta_initialled, satisfactory)
VALUES ((SELECT id FROM defects WHERE title = 'Main rotor vibration'), 1, 'DIAGONAL', 'Torqued main rotor pitch links and tracked rotor.', NULL, 'MECH-105', 'F', 2.0, FALSE, NULL);

-- 19. TI findings, form -13-3 (QC worksheet).
INSERT INTO ti_findings (defect_id, organization, type_inspection, inspection_context, findings, ti_pid, ti_man_hours, insp_ok)
VALUES ((SELECT id FROM defects WHERE title = 'VHF radio intermittent'), 'Quality Control', 'In-process / final inspection', 'IN_PROCESS_FINAL', 'Radio installation inspected; operational check satisfactory.', 'TI-101', 0.5, TRUE);
INSERT INTO ti_findings (defect_id, organization, type_inspection, inspection_context, findings, ti_pid, ti_man_hours, insp_ok)
VALUES ((SELECT id FROM defects WHERE title = 'Hydraulic pump leak'), 'Quality Control', 'In-process / final inspection', 'IN_PROCESS_FINAL', 'Pump installation torque verified; no leaks at ground run.', 'TI-102', 1.0, TRUE);

-- 20. Logbook entries (Log Book).
INSERT INTO logbook_entries (asset_id, entry_date, entry_type, description, flight_hours, flight_cycles, crs_reference, created_by)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), DATE '2026-12-06', 'FLIGHT', 'Training flight, 2.0 hours; main rotor vibration reported.', 2.0, 1, NULL, 'Pilot');
INSERT INTO logbook_entries (asset_id, entry_date, entry_type, description, flight_hours, flight_cycles, crs_reference, created_by)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), DATE '2026-12-03', 'MAINTENANCE', 'VHF radio replaced under WO-0002; operational check satisfactory.', NULL, NULL, 'WO-0002', 'Avionics Technician');
INSERT INTO logbook_entries (asset_id, entry_date, entry_type, description, flight_hours, flight_cycles, crs_reference, created_by)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), DATE '2026-12-05', 'DEFECT', 'Engine oil leak reported, X symbol; aircraft grounded.', 2100.0, 1400, 'WO-0003', 'Pilot');
INSERT INTO logbook_entries (asset_id, entry_date, entry_type, description, flight_hours, flight_cycles, crs_reference, created_by)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), DATE '2026-12-04', 'INSPECTION', '50-hr special inspection started; tail rotor drive shaft checked.', NULL, NULL, NULL, 'Mechanic');

-- 21. Historical records (Historical view).
INSERT INTO historical_records (asset_id, part_id, record_type, event_date, description, hours_at_event, cycles_at_event, reference)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM parts WHERE serial_number = 'VHF-1001'),
        'INSTALLATION', DATE '2026-12-03', 'VHF radio VHF-1001 installed under WO-0002.', 1240.5, 850, 'WO-0002');
INSERT INTO historical_records (asset_id, part_id, record_type, event_date, description, hours_at_event, cycles_at_event, reference)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), NULL,
        'INSPECTION', DATE '2026-12-01', '25-hr special inspection completed.', 1235.0, 846, '25-hr Special Inspection');
INSERT INTO historical_records (asset_id, part_id, record_type, event_date, description, hours_at_event, cycles_at_event, reference)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'),
        (SELECT id FROM parts WHERE serial_number = 'HP-4455'),
        'REMOVAL', DATE '2026-12-05', 'Hydraulic pump HP-4455 removed for cannibalization to HELI-001 (CANN-0001).', 2100.0, 1400, 'CANN-0001');

-- 22. Modifications, form -5 (Historical, Modifications).
INSERT INTO modifications (asset_id, part_id, modification_number, title, description, mwo_reference, compliance_status, applied_date)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), NULL, 'MOD-2026-002', 'Tail rotor drive shaft reinforcement', 'Drive shaft reinforcement kit fitted per the modification work order.', 'MWO-2026-021', 'APPLIED', DATE '2026-11-10');
INSERT INTO modifications (asset_id, part_id, modification_number, title, description, mwo_reference, compliance_status, applied_date)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), NULL, 'MOD-2026-003', 'VHF radio upgrade to digital', 'Analogue VHF radio replaced with a digital unit.', 'MWO-2026-022', 'APPLIED', DATE '2026-12-03');

-- 23. Directives (Directives page): SB, MWO, SOF and ASAM. The MWO and
--     SOF/ASAM rows match the modification (step 22) and the -18
--     inspections (step 6) the app would auto-create for them.
INSERT INTO ad_sb_records (asset_id, part_id, reference_number, title, type, applicability, due_date, status)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), NULL, 'SB-214-2026-05', 'Bell 214A hydraulic servo inspection', 'SB', 'Bell 214A hydraulic servos, all serials', DATE '2027-02-01', 'PENDING');
INSERT INTO ad_sb_records (asset_id, part_id, reference_number, title, type, applicability, due_date, status)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), NULL, 'MWO-2026-021', 'Tail rotor drive shaft reinforcement', 'MWO', 'AH-1J tail rotor drive shafts', DATE '2026-11-10', 'COMPLIED');
INSERT INTO ad_sb_records (asset_id, part_id, reference_number, title, type, applicability, due_date, status)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'), NULL, 'SOF-2026-018', 'Engine oil system inspection - safety of flight', 'SOF', 'AH-1J engines, all serials', DATE '2026-12-20', 'APPLICABLE');
INSERT INTO ad_sb_records (asset_id, part_id, reference_number, title, type, applicability, due_date, status)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-001'), NULL, 'ASAM-2026-009', 'Main rotor head bolt torque check', 'ASAM', 'Bell 214A main rotor heads', DATE '2026-12-28', 'APPLICABLE');

-- 24. Cannibalization (Historical, Cannibalization): a second, REQUESTED
--     one — servo from grounded HELI-002 to HELI-001. Recording it does
--     not move the part; the move happens at INSTALLED status.
INSERT INTO cannibalizations (donor_asset_id, receiving_asset_id, part_id, cannibalization_number, reason, authorization_by, authorized_date, status, removed_date, installed_date)
VALUES ((SELECT id FROM assets WHERE code = 'HELI-002'),
        (SELECT id FROM assets WHERE code = 'HELI-001'),
        (SELECT id FROM parts WHERE serial_number = 'HS-2201'),
        'CANN-0002', 'Hydraulic servo required for HELI-001; no spare in stock.', NULL, NULL, 'REQUESTED', NULL, NULL);
