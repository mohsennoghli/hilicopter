-- V31: information for the aircraft types list and the parts bank, so
-- no type or bank part is an empty record. Types get manufacturer,
-- role, engine count and a short description; bank parts get their
-- parent assembly and position from the installed parts, and any
-- missing manufacturer / life limit is filled with a sample value.

ALTER TABLE aircraft_types ADD COLUMN manufacturer VARCHAR(100);
ALTER TABLE aircraft_types ADD COLUMN role VARCHAR(100);
ALTER TABLE aircraft_types ADD COLUMN engine_count INT;
ALTER TABLE aircraft_types ADD COLUMN description VARCHAR(500);

UPDATE aircraft_types SET manufacturer = 'Bell Helicopter', role = 'Utility / Transport', engine_count = 1,
    description = 'Single-engine utility helicopter; main Iranian Army Aviation workhorse for transport and rescue.'
    WHERE name = 'Bell 214A';
UPDATE aircraft_types SET manufacturer = 'Bell Helicopter', role = 'Attack', engine_count = 2,
    description = 'Twin-engine attack helicopter (SeaCobra) for close air support and anti-armor missions.'
    WHERE name = 'AH-1J';
UPDATE aircraft_types SET manufacturer = 'Boeing Vertol', role = 'Heavy Transport', engine_count = 2,
    description = 'Tandem-rotor heavy-lift transport helicopter for troops, cargo and external loads.'
    WHERE name = 'CH-47C';
UPDATE aircraft_types SET manufacturer = 'Agusta-Bell', role = 'Light Utility / Training', engine_count = 1,
    description = 'Light single-engine helicopter used for training, liaison and light utility duties.'
    WHERE name = 'AB-206';
UPDATE aircraft_types SET manufacturer = 'Bell Helicopter', role = 'Utility / Transport', engine_count = 2,
    description = 'Twin-engine utility helicopter for transport, search and rescue and naval support.'
    WHERE name = 'Bell 212';
UPDATE aircraft_types SET manufacturer = 'Agusta-Bell', role = 'Utility / Transport', engine_count = 1,
    description = 'Single-engine utility transport helicopter (Huey family) for troop and cargo transport.'
    WHERE name = 'AB-205';
UPDATE aircraft_types SET manufacturer = 'Mil', role = 'Transport', engine_count = 2,
    description = 'Twin-engine medium transport helicopter for troops, cargo and rescue missions.'
    WHERE name = 'Mi-17';
UPDATE aircraft_types SET manufacturer = 'Mil', role = 'Transport', engine_count = 2,
    description = 'Export transport variant of the Mi-17 family with improved engines and avionics.'
    WHERE name = 'Mi-171';
UPDATE aircraft_types SET manufacturer = 'HESA', role = 'Light Attack / Reconnaissance', engine_count = 1,
    description = 'Iranian light attack and reconnaissance helicopter developed from the Bell 206 family.'
    WHERE name = 'Shahed 285';
UPDATE aircraft_types SET manufacturer = 'HESA', role = 'Light Utility / Training', engine_count = 1,
    description = 'Iranian light utility and training helicopter developed from the Bell 206 family.'
    WHERE name = 'Shahed 278';
UPDATE aircraft_types SET manufacturer = 'Sikorsky', role = 'Naval Anti-Submarine', engine_count = 2,
    description = 'Twin-engine naval helicopter for anti-submarine warfare and maritime patrol.'
    WHERE name = 'SH-3D';
UPDATE aircraft_types SET manufacturer = 'Sikorsky', role = 'Naval Mine Countermeasures', engine_count = 2,
    description = 'Heavy naval helicopter for mine countermeasures and heavy external lift.'
    WHERE name = 'RH-53D';
UPDATE aircraft_types SET manufacturer = 'Mil', role = 'Attack / Transport', engine_count = 2,
    description = 'Twin-engine attack helicopter with a troop cabin, for assault and fire support.'
    WHERE name = 'Mi-24';
UPDATE aircraft_types SET manufacturer = 'Mil', role = 'Attack', engine_count = 2,
    description = 'Twin-engine dedicated attack helicopter (Night Hunter) for anti-armor missions.'
    WHERE name = 'Mi-28NE';

ALTER TABLE part_catalog ADD COLUMN assembly_name VARCHAR(200);
ALTER TABLE part_catalog ADD COLUMN position VARCHAR(100);

-- Parent assembly and position from the installed parts of the same
-- type and part number.
UPDATE part_catalog SET assembly_name = (
    SELECT MIN(a.name) FROM parts p
    JOIN assemblies a ON a.id = p.assembly_id
    JOIN assets ast ON ast.id = a.asset_id
    JOIN aircraft_types t ON t.name = ast.type
    WHERE t.code = part_catalog.aircraft_type_code
      AND p.part_number = part_catalog.part_number)
WHERE assembly_name IS NULL;

UPDATE part_catalog SET position = (
    SELECT MIN(a.position) FROM parts p
    JOIN assemblies a ON a.id = p.assembly_id
    JOIN assets ast ON ast.id = a.asset_id
    JOIN aircraft_types t ON t.name = ast.type
    WHERE t.code = part_catalog.aircraft_type_code
      AND p.part_number = part_catalog.part_number
      AND a.position IS NOT NULL)
WHERE position IS NULL;

UPDATE part_catalog SET assembly_name = 'Airframe' WHERE assembly_name IS NULL;
UPDATE part_catalog SET position = 'Installed' WHERE position IS NULL;

-- No empty manufacturer / life limit in the bank: manufacturer falls
-- back to the aircraft manufacturer, life limits to sample values.
UPDATE part_catalog SET manufacturer = (
    SELECT t.manufacturer FROM aircraft_types t
    WHERE t.code = part_catalog.aircraft_type_code)
WHERE manufacturer IS NULL OR TRIM(manufacturer) = '';

UPDATE part_catalog SET life_limit_hours = 1200 WHERE life_limit_hours IS NULL;
UPDATE part_catalog SET life_limit_cycles = 3000 WHERE life_limit_cycles IS NULL;
