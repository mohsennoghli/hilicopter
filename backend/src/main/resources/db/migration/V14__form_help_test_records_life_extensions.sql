-- V14: Form help seed rows for Test Records and Life Extensions (form_helps).
-- The two forms had no form code at all in V13; their help texts are added
-- here so the Help button and the Form Help admin page cover all 19 codes.
-- Texts come from the training manual section 2 and the service rules:
-- Test Records is form 13-3, the QC/TI worksheet; Life Extensions follow
-- the AMCOM-directive rule (directive number + ENGINEERING_ORDER basis).
-- Plain portable SQL: runs on PostgreSQL and H2 (no SERIAL, no ::
-- casts, no ON CONFLICT, no dollar-quoting). Earlier migrations are
-- NOT rewritten.
-- No auth enforcement yet: roles arrive in milestone 2, same as all
-- other admin pages.

INSERT INTO form_helps (form_code, title, body, updated_by) VALUES ('TEST_RECORDS', 'Test Records - Form 13-3', 'Test Records (Form 13-3) hold the results of testing a repair: a ground run, an operational check, a maintenance test flight, or an independent TI inspection. Form 13-3 is the QC/TI worksheet (Technical Inspection Findings). A work order reaches VERIFIED only when it has at least one accepted (PASS) test record, and the TI inspector must be a different person from the one who performed the repair. A corrected defect with the X or Circled X symbol needs independent TI inspection ("Insp OK" with the TI PID) before it can be closed. Test flights are never recorded on Form 13-2; they belong here, on Form 13-3.', 'seed');
INSERT INTO form_helps (form_code, title, body, updated_by) VALUES ('LIFE_EXTENSIONS', 'Life Extensions - Life-Limited Parts', 'Life Extensions record the extension of a life limit for a life-limited part (TC/RC/CC). Only life-limited parts can be extended, and the new limit must be equal to or greater than the old limit. A life extension is not a routine unit-level action: it requires an AMCOM directive number and an ENGINEERING_ORDER basis, approved by the AMCOM engineering/airworthiness authority. The extension record preserves the previous limits as history; on approval, the new limit is applied to the part itself. Parts near their life limit are flagged on the helicopter detail page, so an extension can be requested before the part is due.', 'seed');
