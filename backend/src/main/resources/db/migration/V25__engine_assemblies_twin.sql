-- V25: engine assemblies match the engine records.
--
-- The engines table (V11) has one row per engine: Engine 1 for every
-- aircraft, Engine 2 only for twin-engine types. The assembly-tree
-- seed (V23), however, gave every helicopter a single generic
-- "Engine" assembly with one Engine Module part, so a twin-engine
-- helicopter showed one engine row in its sub-assemblies but two
-- rows in its engine records. This migration aligns the tree:
-- twin-engine types get "Engine 1" (the seeded assembly, renamed)
-- and "Engine 2" (new assembly + Engine Module part). Single-engine
-- types keep their single "Engine" assembly. HELI-002 (AH-1J) has a
-- hand-seeded tree with no engine assembly at all, so both engine
-- assemblies are added there. All steps are guarded and portable
-- (PostgreSQL + H2); existing records are never duplicated.

-- 1. Rename the seeded generic Engine assembly to Engine 1 (twin types).
UPDATE assemblies
SET name = 'Engine 1'
WHERE name = 'Engine'
  AND code LIKE 'ASM-%-ENG'
  AND asset_id IN (SELECT id FROM assets
                   WHERE type IN ('CH-47C', 'AH-1J', 'Bell 212', 'Mi-17', 'Mi-171',
                                  'Mi-24', 'Mi-28NE', 'SH-3D', 'RH-53D'));

-- 2. Add the Engine 2 assembly next to it (twin types with seeded tree).
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
SELECT a.id, root.id, 'Engine 2', 'MAJOR_ASSEMBLY', 'Engine bay', 'ASM-' || a.code || '-ENG2'
FROM assets a
JOIN assemblies root ON root.asset_id = a.id AND root.code = 'ASM-' || a.code || '-AIR'
WHERE a.type IN ('CH-47C', 'AH-1J', 'Bell 212', 'Mi-17', 'Mi-171',
                 'Mi-24', 'Mi-28NE', 'SH-3D', 'RH-53D')
  AND EXISTS (SELECT 1 FROM assemblies x WHERE x.code = 'ASM-' || a.code || '-ENG')
  AND NOT EXISTS (SELECT 1 FROM assemblies x WHERE x.code = 'ASM-' || a.code || '-ENG2');

-- 3. Engine Module part on each new Engine 2 assembly (mirrors V23).
INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status,
                   tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles,
                   life_limit_date, is_life_limited, release_cert_number, installed_date,
                   hours_at_install, cycles_at_install, ad_sb_status)
SELECT asm.id, 'ENG-1000', 'SN-' || a.code || '-ENG2', 'Engine Module', 'Sample Manufacturer',
       'INSTALLED', a.total_hours, a.total_cycles, 0, 5000, 3000, DATE '2030-12-31', TRUE,
       'CERT-' || a.code || '-ENG2', DATE '2026-01-15', a.total_hours, a.total_cycles, 'COMPLIED'
FROM assets a
JOIN assemblies asm ON asm.asset_id = a.id AND asm.code = 'ASM-' || a.code || '-ENG2'
WHERE NOT EXISTS (SELECT 1 FROM parts p WHERE p.serial_number = 'SN-' || a.code || '-ENG2');

-- 4. HELI-002 (AH-1J, hand-seeded tree, no engine assembly): add both.
INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
SELECT a.id, root.id, 'Engine 1', 'MAJOR_ASSEMBLY', 'Engine bay', 'ASM-ENG1-002'
FROM assets a
JOIN assemblies root ON root.code = 'ASM-AIR-002'
WHERE a.code = 'HELI-002'
  AND NOT EXISTS (SELECT 1 FROM assemblies x WHERE x.code = 'ASM-ENG1-002');

INSERT INTO assemblies (asset_id, parent_assembly_id, name, assembly_type, position, code)
SELECT a.id, root.id, 'Engine 2', 'MAJOR_ASSEMBLY', 'Engine bay', 'ASM-ENG2-002'
FROM assets a
JOIN assemblies root ON root.code = 'ASM-AIR-002'
WHERE a.code = 'HELI-002'
  AND NOT EXISTS (SELECT 1 FROM assemblies x WHERE x.code = 'ASM-ENG2-002');

INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status,
                   tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles,
                   life_limit_date, is_life_limited, release_cert_number, installed_date,
                   hours_at_install, cycles_at_install, ad_sb_status)
SELECT asm.id, 'ENG-1000', 'SN-HELI-002-ENG1', 'Engine Module', 'Sample Manufacturer',
       'INSTALLED', a.total_hours, a.total_cycles, 0, 5000, 3000, DATE '2030-12-31', TRUE,
       'CERT-HELI-002-ENG1', DATE '2026-01-15', a.total_hours, a.total_cycles, 'COMPLIED'
FROM assets a
JOIN assemblies asm ON asm.code = 'ASM-ENG1-002'
WHERE a.code = 'HELI-002'
  AND NOT EXISTS (SELECT 1 FROM parts p WHERE p.serial_number = 'SN-HELI-002-ENG1');

INSERT INTO parts (assembly_id, part_number, serial_number, nomenclature, manufacturer, status,
                   tsn_hours, csn_cycles, tso_hours, life_limit_hours, life_limit_cycles,
                   life_limit_date, is_life_limited, release_cert_number, installed_date,
                   hours_at_install, cycles_at_install, ad_sb_status)
SELECT asm.id, 'ENG-1000', 'SN-HELI-002-ENG2', 'Engine Module', 'Sample Manufacturer',
       'INSTALLED', a.total_hours, a.total_cycles, 0, 5000, 3000, DATE '2030-12-31', TRUE,
       'CERT-HELI-002-ENG2', DATE '2026-01-15', a.total_hours, a.total_cycles, 'COMPLIED'
FROM assets a
JOIN assemblies asm ON asm.code = 'ASM-ENG2-002'
WHERE a.code = 'HELI-002'
  AND NOT EXISTS (SELECT 1 FROM parts p WHERE p.serial_number = 'SN-HELI-002-ENG2');
