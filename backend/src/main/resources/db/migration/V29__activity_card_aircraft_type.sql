-- V29: activity cards belong to an aircraft type (each type has many cards).
ALTER TABLE activity_cards ADD COLUMN aircraft_type VARCHAR(50);

-- Backfill from the first applicable type already recorded on the card.
UPDATE activity_cards
SET aircraft_type = TRIM(SUBSTRING(applicable_types FROM 1 FOR
    CASE WHEN POSITION(',' IN applicable_types) > 0
         THEN POSITION(',' IN applicable_types) - 1
         ELSE LENGTH(applicable_types) END))
WHERE aircraft_type IS NULL
  AND applicable_types IS NOT NULL
  AND TRIM(applicable_types) <> '';

-- Cards with no applicable type recorded belong to the Bell 214A fleet.
UPDATE activity_cards SET aircraft_type = 'Bell 214A' WHERE aircraft_type IS NULL;
