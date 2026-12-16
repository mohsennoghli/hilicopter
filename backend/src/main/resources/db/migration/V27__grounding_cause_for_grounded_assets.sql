-- Every grounded helicopter must have a real grounding fault behind it:
-- the management dashboard shows that fault as the grounding cause.
-- Grounded assets whose open faults were all non-grounding get their
-- earliest open fault promoted to a grounding (Red X) fault.
UPDATE defects
SET grounding = TRUE,
    status_symbol = 'X'
WHERE id IN (
    SELECT MIN(d.id)
    FROM defects d
    JOIN assets a ON a.id = d.asset_id
    WHERE a.status = 'GROUNDED'
      AND d.status IN ('OPEN', 'IN_PROGRESS')
      AND NOT EXISTS (
          SELECT 1 FROM defects g
          WHERE g.asset_id = d.asset_id
            AND g.grounding = TRUE
            AND g.status IN ('OPEN', 'IN_PROGRESS')
      )
    GROUP BY d.asset_id
);
