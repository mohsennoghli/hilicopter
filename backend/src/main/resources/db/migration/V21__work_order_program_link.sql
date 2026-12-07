-- V21: link a work order to the -16 program it was generated from.
--
-- Automatic work-order generation (Wave 3) creates one DRAFT work order
-- per due program. The link lives here, on work_orders, so the
-- duplicate check ("does this program already have an OPEN work order?")
-- is one indexed lookup instead of a scan. Nullable: work orders created
-- from a defect, by hand, or before V21 have no program. ON DELETE SET
-- NULL: deleting a program must not delete the work already ordered.
ALTER TABLE work_orders ADD COLUMN program_id BIGINT REFERENCES programs (id) ON DELETE SET NULL;
CREATE INDEX idx_work_orders_program_id ON work_orders (program_id);
