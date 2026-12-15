-- V26: helicopter home base / station (location).
--
-- Every helicopter is based somewhere — Isfahan, Masjed Soleyman,
-- Mehrabad Airport, ... The location is shown in the fleet grid and
-- is searchable. Sample locations are assigned by type group to the
-- bases those types plausibly serve from (naval types on the coast,
-- Army Aviation types at Isfahan / Masjed Soleyman / Kerman /
-- Mashhad / Mehrabad, ...), spread deterministically by asset id.
-- Only rows without a location are filled, so real data entered
-- later is never overwritten. Portable SQL (PostgreSQL + H2).

ALTER TABLE assets ADD COLUMN location VARCHAR(100);

-- Naval types: coast bases.
UPDATE assets
SET location = CASE WHEN MOD(id, 2) = 0 THEN 'Bandar Abbas' ELSE 'Bushehr' END
WHERE location IS NULL
  AND type IN ('SH-3D', 'RH-53D');

-- Sepah types.
UPDATE assets
SET location = CASE MOD(id, 4)
                 WHEN 0 THEN 'Mehrabad Airport'
                 WHEN 1 THEN 'Isfahan'
                 WHEN 2 THEN 'Kermanshah'
                 ELSE 'Shiraz' END
WHERE location IS NULL
  AND type IN ('Shahed 285', 'Shahed 278', 'Mi-171', 'Mi-24', 'Mi-28NE');

-- Army Aviation types.
UPDATE assets
SET location = CASE MOD(id, 5)
                 WHEN 0 THEN 'Isfahan'
                 WHEN 1 THEN 'Masjed Soleyman'
                 WHEN 2 THEN 'Kerman'
                 WHEN 3 THEN 'Mashhad'
                 ELSE 'Mehrabad Airport' END
WHERE location IS NULL
  AND type IN ('AH-1J', 'CH-47C', 'AB-205', 'Bell 214A');

-- Police / remaining types.
UPDATE assets
SET location = CASE MOD(id, 5)
                 WHEN 0 THEN 'Mehrabad Airport'
                 WHEN 1 THEN 'Zahedan'
                 WHEN 2 THEN 'Kerman'
                 WHEN 3 THEN 'Mashhad'
                 ELSE 'Isfahan' END
WHERE location IS NULL
  AND type IN ('Mi-17', 'AB-206', 'Bell 212');

-- HELI-001 is the Isfahan Bell 214A.
UPDATE assets SET location = 'Isfahan' WHERE code = 'HELI-001';
