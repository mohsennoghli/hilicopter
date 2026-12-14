-- A cannibalized part has no assembly between REMOVED and INSTALLED.
-- The entity already models assembly as nullable; align the schema.
ALTER TABLE parts ALTER COLUMN assembly_id DROP NOT NULL;
