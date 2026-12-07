-- V20: remember the donor assembly of a cannibalization.
--
-- The part's own assembly link is cleared when the cannibalization reaches
-- REMOVED, so without this column the INSTALLED step could no longer find
-- the matching assembly (same name) on the receiving aircraft. Nullable:
-- rows recorded before V20 get their value filled in when they pass
-- through REMOVED; rows that never do keep NULL and fail the INSTALLED
-- step loudly instead of guessing.
ALTER TABLE cannibalizations ADD COLUMN donor_assembly_name VARCHAR(200);
