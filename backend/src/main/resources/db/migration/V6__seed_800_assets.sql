-- Seed data, 2026-12-06: bulk fleet for pagination testing.
-- 798 more assets (HELI-003 .. HELI-800), bringing the fleet to 800 in total.
-- Types: UH-60 (majority), CH-47F, AH-64, Bell 212. Statuses: mostly
-- AIRWORTHY, some IN_MAINTENANCE / GROUNDED / RETIRED (RETIRED has no
-- next-maintenance due date). Plain portable SQL: runs on PostgreSQL and H2.

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-003', 'UH-60', 'UH-60', '90-10003', 'N103HM', 'AIRWORTHY', 3054.8, 2132, 2132, DATE '2027-02-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-004', 'UH-60', 'UH-60', '90-10004', 'N104HM', 'IN_MAINTENANCE', 1458.1, 1035, 1035, DATE '2026-12-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-005', 'UH-60', 'UH-60', '90-10005', 'N105HM', 'IN_MAINTENANCE', 329.4, 222, 222, DATE '2027-02-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-006', 'AH-64', 'AH-64', '86-10006', 'N106HM', 'AIRWORTHY', 2933.9, 2194, 2194, DATE '2027-06-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-007', 'CH-47F', 'CH-47F', '87-10007', 'N107HM', 'IN_MAINTENANCE', 2778.3, 1832, 1832, DATE '2027-01-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-008', 'Bell 212', 'Bell 212', '70-10008', 'N108HM', 'AIRWORTHY', 2801.2, 1737, 1737, DATE '2027-05-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-009', 'CH-47F', 'CH-47F', '87-10009', 'N109HM', 'AIRWORTHY', 1975.0, 1191, 1191, DATE '2027-05-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-010', 'UH-60', 'UH-60', '90-10010', 'N110HM', 'AIRWORTHY', 3918.5, 2508, 2508, DATE '2027-04-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-011', 'UH-60', 'UH-60', '90-10011', 'N111HM', 'AIRWORTHY', 2220.6, 1616, 1616, DATE '2027-06-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-012', 'CH-47F', 'CH-47F', '87-10012', 'N112HM', 'AIRWORTHY', 2697.8, 1648, 1648, DATE '2027-04-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-013', 'UH-60', 'UH-60', '90-10013', 'N113HM', 'IN_MAINTENANCE', 451.8, 321, 321, DATE '2026-12-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-014', 'UH-60', 'UH-60', '90-10014', 'N114HM', 'AIRWORTHY', 1663.5, 1092, 1092, DATE '2027-01-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-015', 'UH-60', 'UH-60', '90-10015', 'N115HM', 'AIRWORTHY', 2321.4, 1411, 1411, DATE '2027-06-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-016', 'UH-60', 'UH-60', '90-10016', 'N116HM', 'AIRWORTHY', 1371.2, 919, 919, DATE '2027-03-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-017', 'UH-60', 'UH-60', '90-10017', 'N117HM', 'AIRWORTHY', 3544.1, 2559, 2559, DATE '2027-05-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-018', 'UH-60', 'UH-60', '90-10018', 'N118HM', 'IN_MAINTENANCE', 2426.9, 1459, 1459, DATE '2027-03-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-019', 'CH-47F', 'CH-47F', '87-10019', 'N119HM', 'RETIRED', 652.8, 415, 415, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-020', 'UH-60', 'UH-60', '90-10020', 'N120HM', 'AIRWORTHY', 2005.7, 1492, 1492, DATE '2027-04-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-021', 'UH-60', 'UH-60', '90-10021', 'N121HM', 'AIRWORTHY', 137.3, 91, 91, DATE '2027-05-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-022', 'CH-47F', 'CH-47F', '87-10022', 'N122HM', 'AIRWORTHY', 2271.8, 1444, 1444, DATE '2027-04-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-023', 'Bell 212', 'Bell 212', '70-10023', 'N123HM', 'AIRWORTHY', 2980.9, 1843, 1843, DATE '2026-12-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-024', 'UH-60', 'UH-60', '90-10024', 'N124HM', 'AIRWORTHY', 2967.9, 1799, 1799, DATE '2027-05-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-025', 'Bell 212', 'Bell 212', '70-10025', 'N125HM', 'AIRWORTHY', 1904.2, 1287, 1287, DATE '2027-03-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-026', 'UH-60', 'UH-60', '90-10026', 'N126HM', 'AIRWORTHY', 3641.1, 2689, 2689, DATE '2027-02-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-027', 'UH-60', 'UH-60', '90-10027', 'N127HM', 'AIRWORTHY', 1386.8, 991, 991, DATE '2027-04-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-028', 'UH-60', 'UH-60', '90-10028', 'N128HM', 'AIRWORTHY', 1956.9, 1325, 1325, DATE '2027-05-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-029', 'CH-47F', 'CH-47F', '87-10029', 'N129HM', 'IN_MAINTENANCE', 1756.3, 1191, 1191, DATE '2027-04-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-030', 'CH-47F', 'CH-47F', '87-10030', 'N130HM', 'AIRWORTHY', 3098.9, 2236, 2236, DATE '2027-01-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-031', 'UH-60', 'UH-60', '90-10031', 'N131HM', 'AIRWORTHY', 1510.7, 1123, 1123, DATE '2027-05-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-032', 'UH-60', 'UH-60', '90-10032', 'N132HM', 'AIRWORTHY', 753.3, 469, 469, DATE '2027-05-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-033', 'CH-47F', 'CH-47F', '87-10033', 'N133HM', 'GROUNDED', 2720.2, 1951, 1951, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-034', 'UH-60', 'UH-60', '90-10034', 'N134HM', 'IN_MAINTENANCE', 2044.7, 1285, 1285, DATE '2027-03-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-035', 'UH-60', 'UH-60', '90-10035', 'N135HM', 'AIRWORTHY', 1044.4, 631, 631, DATE '2027-01-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-036', 'UH-60', 'UH-60', '90-10036', 'N136HM', 'AIRWORTHY', 3316.4, 2306, 2306, DATE '2027-03-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-037', 'UH-60', 'UH-60', '90-10037', 'N137HM', 'AIRWORTHY', 3430.9, 2441, 2441, DATE '2027-05-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-038', 'UH-60', 'UH-60', '90-10038', 'N138HM', 'AIRWORTHY', 3428.4, 2091, 2091, DATE '2027-05-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-039', 'CH-47F', 'CH-47F', '87-10039', 'N139HM', 'AIRWORTHY', 564.4, 367, 367, DATE '2027-04-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-040', 'UH-60', 'UH-60', '90-10040', 'N140HM', 'AIRWORTHY', 2844.9, 1982, 1982, DATE '2027-02-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-041', 'UH-60', 'UH-60', '90-10041', 'N141HM', 'AIRWORTHY', 940.0, 612, 612, DATE '2027-05-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-042', 'UH-60', 'UH-60', '90-10042', 'N142HM', 'IN_MAINTENANCE', 1599.0, 968, 968, DATE '2027-02-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-043', 'CH-47F', 'CH-47F', '87-10043', 'N143HM', 'AIRWORTHY', 330.2, 202, 202, DATE '2027-02-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-044', 'UH-60', 'UH-60', '90-10044', 'N144HM', 'AIRWORTHY', 2496.1, 1581, 1581, DATE '2027-03-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-045', 'CH-47F', 'CH-47F', '87-10045', 'N145HM', 'AIRWORTHY', 102.6, 66, 66, DATE '2027-05-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-046', 'UH-60', 'UH-60', '90-10046', 'N146HM', 'AIRWORTHY', 735.2, 521, 521, DATE '2027-06-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-047', 'UH-60', 'UH-60', '90-10047', 'N147HM', 'AIRWORTHY', 2834.8, 1984, 1984, DATE '2027-04-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-048', 'UH-60', 'UH-60', '90-10048', 'N148HM', 'AIRWORTHY', 320.0, 194, 194, DATE '2026-12-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-049', 'CH-47F', 'CH-47F', '87-10049', 'N149HM', 'AIRWORTHY', 803.4, 521, 521, DATE '2027-03-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-050', 'UH-60', 'UH-60', '90-10050', 'N150HM', 'AIRWORTHY', 2119.3, 1305, 1305, DATE '2027-04-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-051', 'UH-60', 'UH-60', '90-10051', 'N151HM', 'AIRWORTHY', 1051.5, 780, 780, DATE '2027-05-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-052', 'UH-60', 'UH-60', '90-10052', 'N152HM', 'AIRWORTHY', 3497.6, 2395, 2395, DATE '2027-06-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-053', 'UH-60', 'UH-60', '90-10053', 'N153HM', 'AIRWORTHY', 1490.6, 1029, 1029, DATE '2027-06-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-054', 'CH-47F', 'CH-47F', '87-10054', 'N154HM', 'AIRWORTHY', 1069.9, 748, 748, DATE '2027-01-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-055', 'UH-60', 'UH-60', '90-10055', 'N155HM', 'AIRWORTHY', 2891.1, 1880, 1880, DATE '2027-06-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-056', 'UH-60', 'UH-60', '90-10056', 'N156HM', 'AIRWORTHY', 3489.9, 2340, 2340, DATE '2027-05-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-057', 'UH-60', 'UH-60', '90-10057', 'N157HM', 'AIRWORTHY', 2653.0, 1835, 1835, DATE '2027-03-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-058', 'AH-64', 'AH-64', '86-10058', 'N158HM', 'AIRWORTHY', 503.5, 308, 308, DATE '2027-05-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-059', 'UH-60', 'UH-60', '90-10059', 'N159HM', 'AIRWORTHY', 2392.4, 1647, 1647, DATE '2026-12-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-060', 'AH-64', 'AH-64', '86-10060', 'N160HM', 'AIRWORTHY', 2324.8, 1666, 1666, DATE '2027-01-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-061', 'AH-64', 'AH-64', '86-10061', 'N161HM', 'AIRWORTHY', 1729.6, 1096, 1096, DATE '2027-05-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-062', 'UH-60', 'UH-60', '90-10062', 'N162HM', 'AIRWORTHY', 1585.6, 1096, 1096, DATE '2026-12-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-063', 'UH-60', 'UH-60', '90-10063', 'N163HM', 'IN_MAINTENANCE', 3750.9, 2460, 2460, DATE '2027-02-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-064', 'AH-64', 'AH-64', '86-10064', 'N164HM', 'AIRWORTHY', 3463.2, 2252, 2252, DATE '2027-03-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-065', 'UH-60', 'UH-60', '90-10065', 'N165HM', 'AIRWORTHY', 3598.8, 2211, 2211, DATE '2027-02-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-066', 'UH-60', 'UH-60', '90-10066', 'N166HM', 'AIRWORTHY', 890.4, 667, 667, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-067', 'UH-60', 'UH-60', '90-10067', 'N167HM', 'IN_MAINTENANCE', 2782.5, 1935, 1935, DATE '2027-02-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-068', 'CH-47F', 'CH-47F', '87-10068', 'N168HM', 'IN_MAINTENANCE', 243.4, 171, 171, DATE '2027-01-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-069', 'UH-60', 'UH-60', '90-10069', 'N169HM', 'IN_MAINTENANCE', 1053.8, 655, 655, DATE '2027-05-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-070', 'AH-64', 'AH-64', '86-10070', 'N170HM', 'AIRWORTHY', 1474.6, 966, 966, DATE '2027-04-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-071', 'AH-64', 'AH-64', '86-10071', 'N171HM', 'RETIRED', 631.8, 472, 472, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-072', 'CH-47F', 'CH-47F', '87-10072', 'N172HM', 'AIRWORTHY', 3991.0, 2843, 2843, DATE '2027-03-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-073', 'CH-47F', 'CH-47F', '87-10073', 'N173HM', 'AIRWORTHY', 2997.6, 1891, 1891, DATE '2027-06-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-074', 'UH-60', 'UH-60', '90-10074', 'N174HM', 'AIRWORTHY', 1873.3, 1389, 1389, DATE '2027-01-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-075', 'AH-64', 'AH-64', '86-10075', 'N175HM', 'AIRWORTHY', 1005.0, 667, 667, DATE '2027-01-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-076', 'UH-60', 'UH-60', '90-10076', 'N176HM', 'AIRWORTHY', 3672.5, 2552, 2552, DATE '2027-02-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-077', 'UH-60', 'UH-60', '90-10077', 'N177HM', 'RETIRED', 3622.1, 2174, 2174, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-078', 'Bell 212', 'Bell 212', '70-10078', 'N178HM', 'AIRWORTHY', 1962.0, 1322, 1322, DATE '2027-01-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-079', 'Bell 212', 'Bell 212', '70-10079', 'N179HM', 'GROUNDED', 2192.2, 1553, 1553, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-080', 'AH-64', 'AH-64', '86-10080', 'N180HM', 'GROUNDED', 3060.2, 2044, 2044, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-081', 'CH-47F', 'CH-47F', '87-10081', 'N181HM', 'AIRWORTHY', 854.3, 538, 538, DATE '2027-02-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-082', 'UH-60', 'UH-60', '90-10082', 'N182HM', 'RETIRED', 1320.4, 868, 868, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-083', 'UH-60', 'UH-60', '90-10083', 'N183HM', 'AIRWORTHY', 2591.0, 1857, 1857, DATE '2027-05-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-084', 'AH-64', 'AH-64', '86-10084', 'N184HM', 'AIRWORTHY', 2332.7, 1498, 1498, DATE '2027-03-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-085', 'CH-47F', 'CH-47F', '87-10085', 'N185HM', 'RETIRED', 2718.8, 1647, 1647, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-086', 'UH-60', 'UH-60', '90-10086', 'N186HM', 'AIRWORTHY', 1181.6, 876, 876, DATE '2027-05-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-087', 'AH-64', 'AH-64', '86-10087', 'N187HM', 'AIRWORTHY', 1010.8, 659, 659, DATE '2027-06-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-088', 'Bell 212', 'Bell 212', '70-10088', 'N188HM', 'AIRWORTHY', 927.0, 662, 662, DATE '2027-04-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-089', 'UH-60', 'UH-60', '90-10089', 'N189HM', 'AIRWORTHY', 3779.7, 2712, 2712, DATE '2026-12-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-090', 'AH-64', 'AH-64', '86-10090', 'N190HM', 'AIRWORTHY', 1907.9, 1425, 1425, DATE '2027-06-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-091', 'Bell 212', 'Bell 212', '70-10091', 'N191HM', 'AIRWORTHY', 334.1, 240, 240, DATE '2027-01-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-092', 'UH-60', 'UH-60', '90-10092', 'N192HM', 'AIRWORTHY', 3167.9, 2225, 2225, DATE '2027-03-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-093', 'Bell 212', 'Bell 212', '70-10093', 'N193HM', 'AIRWORTHY', 1440.5, 1008, 1008, DATE '2027-05-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-094', 'AH-64', 'AH-64', '86-10094', 'N194HM', 'AIRWORTHY', 1610.9, 1062, 1062, DATE '2026-12-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-095', 'UH-60', 'UH-60', '90-10095', 'N195HM', 'GROUNDED', 481.8, 331, 331, DATE '2027-03-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-096', 'UH-60', 'UH-60', '90-10096', 'N196HM', 'AIRWORTHY', 3028.7, 2184, 2184, DATE '2027-03-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-097', 'UH-60', 'UH-60', '90-10097', 'N197HM', 'AIRWORTHY', 2586.7, 1907, 1907, DATE '2027-03-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-098', 'AH-64', 'AH-64', '86-10098', 'N198HM', 'AIRWORTHY', 1068.4, 691, 691, DATE '2027-02-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-099', 'UH-60', 'UH-60', '90-10099', 'N199HM', 'AIRWORTHY', 1589.5, 986, 986, DATE '2027-03-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-100', 'UH-60', 'UH-60', '90-10100', 'N200HM', 'AIRWORTHY', 3806.6, 2533, 2533, DATE '2027-01-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-101', 'UH-60', 'UH-60', '90-10101', 'N201HM', 'AIRWORTHY', 2467.2, 1692, 1692, DATE '2027-03-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-102', 'AH-64', 'AH-64', '86-10102', 'N202HM', 'AIRWORTHY', 2415.4, 1680, 1680, DATE '2026-12-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-103', 'UH-60', 'UH-60', '90-10103', 'N203HM', 'AIRWORTHY', 770.4, 556, 556, DATE '2027-02-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-104', 'CH-47F', 'CH-47F', '87-10104', 'N204HM', 'AIRWORTHY', 102.8, 69, 69, DATE '2027-06-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-105', 'UH-60', 'UH-60', '90-10105', 'N205HM', 'AIRWORTHY', 1171.0, 742, 742, DATE '2027-02-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-106', 'UH-60', 'UH-60', '90-10106', 'N206HM', 'RETIRED', 1311.5, 965, 965, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-107', 'UH-60', 'UH-60', '90-10107', 'N207HM', 'AIRWORTHY', 3421.9, 2332, 2332, DATE '2027-05-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-108', 'UH-60', 'UH-60', '90-10108', 'N208HM', 'AIRWORTHY', 3914.7, 2930, 2930, DATE '2027-05-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-109', 'CH-47F', 'CH-47F', '87-10109', 'N209HM', 'AIRWORTHY', 2553.6, 1858, 1858, DATE '2027-04-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-110', 'CH-47F', 'CH-47F', '87-10110', 'N210HM', 'GROUNDED', 3596.7, 2598, 2598, DATE '2026-12-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-111', 'CH-47F', 'CH-47F', '87-10111', 'N211HM', 'RETIRED', 1544.0, 1000, 1000, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-112', 'UH-60', 'UH-60', '90-10112', 'N212HM', 'IN_MAINTENANCE', 1056.3, 654, 654, DATE '2027-02-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-113', 'UH-60', 'UH-60', '90-10113', 'N213HM', 'AIRWORTHY', 3989.9, 2836, 2836, DATE '2027-05-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-114', 'UH-60', 'UH-60', '90-10114', 'N214HM', 'AIRWORTHY', 2261.3, 1520, 1520, DATE '2027-06-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-115', 'UH-60', 'UH-60', '90-10115', 'N215HM', 'AIRWORTHY', 2471.0, 1492, 1492, DATE '2027-06-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-116', 'UH-60', 'UH-60', '90-10116', 'N216HM', 'AIRWORTHY', 865.5, 556, 556, DATE '2027-03-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-117', 'Bell 212', 'Bell 212', '70-10117', 'N217HM', 'AIRWORTHY', 2539.9, 1670, 1670, DATE '2027-04-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-118', 'UH-60', 'UH-60', '90-10118', 'N218HM', 'AIRWORTHY', 1942.9, 1355, 1355, DATE '2027-06-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-119', 'UH-60', 'UH-60', '90-10119', 'N219HM', 'AIRWORTHY', 217.9, 155, 155, DATE '2027-01-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-120', 'UH-60', 'UH-60', '90-10120', 'N220HM', 'AIRWORTHY', 2183.1, 1352, 1352, DATE '2027-03-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-121', 'AH-64', 'AH-64', '86-10121', 'N221HM', 'AIRWORTHY', 2009.5, 1395, 1395, DATE '2027-02-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-122', 'AH-64', 'AH-64', '86-10122', 'N222HM', 'AIRWORTHY', 219.9, 151, 151, DATE '2027-01-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-123', 'UH-60', 'UH-60', '90-10123', 'N223HM', 'IN_MAINTENANCE', 2002.5, 1287, 1287, DATE '2027-03-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-124', 'UH-60', 'UH-60', '90-10124', 'N224HM', 'RETIRED', 3933.6, 2757, 2757, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-125', 'AH-64', 'AH-64', '86-10125', 'N225HM', 'AIRWORTHY', 2203.1, 1395, 1395, DATE '2027-04-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-126', 'UH-60', 'UH-60', '90-10126', 'N226HM', 'AIRWORTHY', 3531.8, 2159, 2159, DATE '2027-01-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-127', 'CH-47F', 'CH-47F', '87-10127', 'N227HM', 'RETIRED', 3883.7, 2645, 2645, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-128', 'UH-60', 'UH-60', '90-10128', 'N228HM', 'IN_MAINTENANCE', 3964.2, 2616, 2616, DATE '2027-01-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-129', 'UH-60', 'UH-60', '90-10129', 'N229HM', 'AIRWORTHY', 227.0, 151, 151, DATE '2027-03-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-130', 'AH-64', 'AH-64', '86-10130', 'N230HM', 'AIRWORTHY', 3937.3, 2418, 2418, DATE '2026-12-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-131', 'UH-60', 'UH-60', '90-10131', 'N231HM', 'AIRWORTHY', 1274.6, 812, 812, DATE '2027-05-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-132', 'UH-60', 'UH-60', '90-10132', 'N232HM', 'AIRWORTHY', 422.5, 291, 291, DATE '2027-03-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-133', 'UH-60', 'UH-60', '90-10133', 'N233HM', 'AIRWORTHY', 1271.4, 872, 872, DATE '2027-06-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-134', 'AH-64', 'AH-64', '86-10134', 'N234HM', 'AIRWORTHY', 3660.2, 2443, 2443, DATE '2027-03-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-135', 'UH-60', 'UH-60', '90-10135', 'N235HM', 'AIRWORTHY', 3466.4, 2558, 2558, DATE '2026-12-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-136', 'AH-64', 'AH-64', '86-10136', 'N236HM', 'AIRWORTHY', 2765.6, 1846, 1846, DATE '2027-05-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-137', 'UH-60', 'UH-60', '90-10137', 'N237HM', 'AIRWORTHY', 1057.0, 748, 748, DATE '2027-05-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-138', 'CH-47F', 'CH-47F', '87-10138', 'N238HM', 'AIRWORTHY', 104.3, 66, 66, DATE '2027-02-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-139', 'UH-60', 'UH-60', '90-10139', 'N239HM', 'AIRWORTHY', 138.7, 98, 98, DATE '2027-06-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-140', 'UH-60', 'UH-60', '90-10140', 'N240HM', 'AIRWORTHY', 340.8, 223, 223, DATE '2026-12-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-141', 'UH-60', 'UH-60', '90-10141', 'N241HM', 'AIRWORTHY', 2145.6, 1330, 1330, DATE '2027-01-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-142', 'AH-64', 'AH-64', '86-10142', 'N242HM', 'GROUNDED', 2046.8, 1339, 1339, DATE '2027-02-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-143', 'UH-60', 'UH-60', '90-10143', 'N243HM', 'AIRWORTHY', 3603.2, 2282, 2282, DATE '2027-04-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-144', 'UH-60', 'UH-60', '90-10144', 'N244HM', 'AIRWORTHY', 3233.1, 2207, 2207, DATE '2027-05-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-145', 'UH-60', 'UH-60', '90-10145', 'N245HM', 'AIRWORTHY', 1860.6, 1198, 1198, DATE '2027-04-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-146', 'UH-60', 'UH-60', '90-10146', 'N246HM', 'AIRWORTHY', 3942.8, 2601, 2601, DATE '2027-03-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-147', 'CH-47F', 'CH-47F', '87-10147', 'N247HM', 'AIRWORTHY', 1357.7, 867, 867, DATE '2027-06-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-148', 'CH-47F', 'CH-47F', '87-10148', 'N248HM', 'RETIRED', 1789.9, 1183, 1183, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-149', 'CH-47F', 'CH-47F', '87-10149', 'N249HM', 'AIRWORTHY', 3565.4, 2318, 2318, DATE '2027-04-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-150', 'AH-64', 'AH-64', '86-10150', 'N250HM', 'AIRWORTHY', 3448.7, 2287, 2287, DATE '2027-03-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-151', 'UH-60', 'UH-60', '90-10151', 'N251HM', 'AIRWORTHY', 1874.4, 1253, 1253, DATE '2027-03-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-152', 'AH-64', 'AH-64', '86-10152', 'N252HM', 'AIRWORTHY', 3848.9, 2447, 2447, DATE '2027-02-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-153', 'UH-60', 'UH-60', '90-10153', 'N253HM', 'AIRWORTHY', 2133.1, 1316, 1316, DATE '2027-03-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-154', 'UH-60', 'UH-60', '90-10154', 'N254HM', 'RETIRED', 1362.2, 948, 948, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-155', 'UH-60', 'UH-60', '90-10155', 'N255HM', 'IN_MAINTENANCE', 2088.4, 1373, 1373, DATE '2027-04-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-156', 'UH-60', 'UH-60', '90-10156', 'N256HM', 'IN_MAINTENANCE', 971.5, 630, 630, DATE '2027-03-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-157', 'UH-60', 'UH-60', '90-10157', 'N257HM', 'GROUNDED', 3388.8, 2204, 2204, DATE '2027-02-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-158', 'CH-47F', 'CH-47F', '87-10158', 'N258HM', 'AIRWORTHY', 3820.9, 2751, 2751, DATE '2027-04-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-159', 'UH-60', 'UH-60', '90-10159', 'N259HM', 'AIRWORTHY', 2677.4, 1823, 1823, DATE '2027-05-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-160', 'AH-64', 'AH-64', '86-10160', 'N260HM', 'AIRWORTHY', 2791.6, 1846, 1846, DATE '2027-04-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-161', 'UH-60', 'UH-60', '90-10161', 'N261HM', 'AIRWORTHY', 1221.0, 837, 837, DATE '2027-06-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-162', 'Bell 212', 'Bell 212', '70-10162', 'N262HM', 'AIRWORTHY', 1901.6, 1227, 1227, DATE '2026-12-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-163', 'UH-60', 'UH-60', '90-10163', 'N263HM', 'AIRWORTHY', 2008.1, 1428, 1428, DATE '2026-12-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-164', 'UH-60', 'UH-60', '90-10164', 'N264HM', 'IN_MAINTENANCE', 2547.5, 1699, 1699, DATE '2027-03-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-165', 'CH-47F', 'CH-47F', '87-10165', 'N265HM', 'AIRWORTHY', 1896.0, 1204, 1204, DATE '2027-04-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-166', 'UH-60', 'UH-60', '90-10166', 'N266HM', 'AIRWORTHY', 3296.3, 2007, 2007, DATE '2027-02-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-167', 'UH-60', 'UH-60', '90-10167', 'N267HM', 'AIRWORTHY', 3564.1, 2251, 2251, DATE '2027-01-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-168', 'AH-64', 'AH-64', '86-10168', 'N268HM', 'AIRWORTHY', 1658.3, 1063, 1063, DATE '2026-12-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-169', 'CH-47F', 'CH-47F', '87-10169', 'N269HM', 'IN_MAINTENANCE', 774.8, 543, 543, DATE '2027-04-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-170', 'UH-60', 'UH-60', '90-10170', 'N270HM', 'IN_MAINTENANCE', 1965.4, 1253, 1253, DATE '2027-03-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-171', 'UH-60', 'UH-60', '90-10171', 'N271HM', 'AIRWORTHY', 3158.1, 1902, 1902, DATE '2026-12-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-172', 'UH-60', 'UH-60', '90-10172', 'N272HM', 'AIRWORTHY', 3574.7, 2380, 2380, DATE '2027-06-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-173', 'CH-47F', 'CH-47F', '87-10173', 'N273HM', 'AIRWORTHY', 595.3, 427, 427, DATE '2027-05-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-174', 'AH-64', 'AH-64', '86-10174', 'N274HM', 'AIRWORTHY', 1576.4, 1132, 1132, DATE '2027-06-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-175', 'UH-60', 'UH-60', '90-10175', 'N275HM', 'AIRWORTHY', 3025.5, 2199, 2199, DATE '2027-04-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-176', 'Bell 212', 'Bell 212', '70-10176', 'N276HM', 'AIRWORTHY', 425.2, 287, 287, DATE '2027-02-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-177', 'UH-60', 'UH-60', '90-10177', 'N277HM', 'GROUNDED', 2787.2, 1877, 1877, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-178', 'AH-64', 'AH-64', '86-10178', 'N278HM', 'AIRWORTHY', 245.5, 176, 176, DATE '2027-06-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-179', 'UH-60', 'UH-60', '90-10179', 'N279HM', 'AIRWORTHY', 975.8, 593, 593, DATE '2027-01-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-180', 'CH-47F', 'CH-47F', '87-10180', 'N280HM', 'AIRWORTHY', 3331.1, 2491, 2491, DATE '2027-01-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-181', 'UH-60', 'UH-60', '90-10181', 'N281HM', 'AIRWORTHY', 698.4, 484, 484, DATE '2027-02-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-182', 'UH-60', 'UH-60', '90-10182', 'N282HM', 'AIRWORTHY', 3519.5, 2303, 2303, DATE '2026-12-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-183', 'Bell 212', 'Bell 212', '70-10183', 'N283HM', 'AIRWORTHY', 2051.7, 1365, 1365, DATE '2027-01-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-184', 'AH-64', 'AH-64', '86-10184', 'N284HM', 'AIRWORTHY', 1722.9, 1059, 1059, DATE '2027-06-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-185', 'AH-64', 'AH-64', '86-10185', 'N285HM', 'AIRWORTHY', 2585.8, 1600, 1600, DATE '2027-03-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-186', 'AH-64', 'AH-64', '86-10186', 'N286HM', 'GROUNDED', 2475.3, 1739, 1739, DATE '2027-02-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-187', 'UH-60', 'UH-60', '90-10187', 'N287HM', 'AIRWORTHY', 1509.6, 982, 982, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-188', 'CH-47F', 'CH-47F', '87-10188', 'N288HM', 'AIRWORTHY', 1529.0, 1108, 1108, DATE '2026-12-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-189', 'AH-64', 'AH-64', '86-10189', 'N289HM', 'AIRWORTHY', 3295.2, 2220, 2220, DATE '2027-01-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-190', 'UH-60', 'UH-60', '90-10190', 'N290HM', 'AIRWORTHY', 2868.8, 2085, 2085, DATE '2027-03-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-191', 'UH-60', 'UH-60', '90-10191', 'N291HM', 'IN_MAINTENANCE', 3616.8, 2562, 2562, DATE '2027-02-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-192', 'UH-60', 'UH-60', '90-10192', 'N292HM', 'AIRWORTHY', 3842.1, 2313, 2313, DATE '2027-03-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-193', 'UH-60', 'UH-60', '90-10193', 'N293HM', 'AIRWORTHY', 1270.8, 940, 940, DATE '2027-05-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-194', 'AH-64', 'AH-64', '86-10194', 'N294HM', 'AIRWORTHY', 2208.4, 1362, 1362, DATE '2027-02-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-195', 'UH-60', 'UH-60', '90-10195', 'N295HM', 'AIRWORTHY', 2146.2, 1327, 1327, DATE '2027-02-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-196', 'UH-60', 'UH-60', '90-10196', 'N296HM', 'AIRWORTHY', 3669.1, 2300, 2300, DATE '2027-01-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-197', 'UH-60', 'UH-60', '90-10197', 'N297HM', 'AIRWORTHY', 460.1, 311, 311, DATE '2027-05-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-198', 'UH-60', 'UH-60', '90-10198', 'N298HM', 'AIRWORTHY', 2805.5, 1918, 1918, DATE '2027-04-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-199', 'UH-60', 'UH-60', '90-10199', 'N299HM', 'GROUNDED', 3116.9, 2280, 2280, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-200', 'AH-64', 'AH-64', '86-10200', 'N300HM', 'AIRWORTHY', 1243.9, 748, 748, DATE '2027-02-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-201', 'UH-60', 'UH-60', '90-10201', 'N301HM', 'IN_MAINTENANCE', 253.8, 167, 167, DATE '2027-05-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-202', 'UH-60', 'UH-60', '90-10202', 'N302HM', 'AIRWORTHY', 3010.1, 2144, 2144, DATE '2027-05-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-203', 'CH-47F', 'CH-47F', '87-10203', 'N303HM', 'GROUNDED', 1354.8, 865, 865, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-204', 'UH-60', 'UH-60', '90-10204', 'N304HM', 'AIRWORTHY', 3070.5, 1987, 1987, DATE '2027-05-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-205', 'UH-60', 'UH-60', '90-10205', 'N305HM', 'AIRWORTHY', 906.5, 651, 651, DATE '2027-06-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-206', 'AH-64', 'AH-64', '86-10206', 'N306HM', 'AIRWORTHY', 3425.3, 2240, 2240, DATE '2027-01-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-207', 'CH-47F', 'CH-47F', '87-10207', 'N307HM', 'AIRWORTHY', 3239.2, 2004, 2004, DATE '2027-03-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-208', 'UH-60', 'UH-60', '90-10208', 'N308HM', 'IN_MAINTENANCE', 1571.7, 1001, 1001, DATE '2027-05-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-209', 'UH-60', 'UH-60', '90-10209', 'N309HM', 'IN_MAINTENANCE', 968.6, 715, 715, DATE '2027-03-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-210', 'CH-47F', 'CH-47F', '87-10210', 'N310HM', 'RETIRED', 233.4, 141, 141, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-211', 'UH-60', 'UH-60', '90-10211', 'N311HM', 'AIRWORTHY', 3625.9, 2252, 2252, DATE '2027-06-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-212', 'UH-60', 'UH-60', '90-10212', 'N312HM', 'AIRWORTHY', 2907.6, 1878, 1878, DATE '2027-02-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-213', 'Bell 212', 'Bell 212', '70-10213', 'N313HM', 'IN_MAINTENANCE', 789.6, 490, 490, DATE '2027-06-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-214', 'UH-60', 'UH-60', '90-10214', 'N314HM', 'AIRWORTHY', 1043.2, 641, 641, DATE '2027-04-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-215', 'UH-60', 'UH-60', '90-10215', 'N315HM', 'RETIRED', 216.9, 151, 151, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-216', 'UH-60', 'UH-60', '90-10216', 'N316HM', 'AIRWORTHY', 2237.9, 1665, 1665, DATE '2027-06-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-217', 'CH-47F', 'CH-47F', '87-10217', 'N317HM', 'AIRWORTHY', 3394.2, 2229, 2229, DATE '2027-03-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-218', 'CH-47F', 'CH-47F', '87-10218', 'N318HM', 'AIRWORTHY', 267.2, 189, 189, DATE '2027-05-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-219', 'UH-60', 'UH-60', '90-10219', 'N319HM', 'AIRWORTHY', 528.5, 342, 342, DATE '2026-12-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-220', 'AH-64', 'AH-64', '86-10220', 'N320HM', 'GROUNDED', 2506.3, 1515, 1515, DATE '2027-02-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-221', 'UH-60', 'UH-60', '90-10221', 'N321HM', 'AIRWORTHY', 1124.4, 689, 689, DATE '2027-05-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-222', 'UH-60', 'UH-60', '90-10222', 'N322HM', 'AIRWORTHY', 2577.4, 1783, 1783, DATE '2027-05-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-223', 'AH-64', 'AH-64', '86-10223', 'N323HM', 'GROUNDED', 2226.2, 1663, 1663, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-224', 'CH-47F', 'CH-47F', '87-10224', 'N324HM', 'AIRWORTHY', 3178.0, 2225, 2225, DATE '2027-01-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-225', 'UH-60', 'UH-60', '90-10225', 'N325HM', 'AIRWORTHY', 1266.4, 844, 844, DATE '2027-04-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-226', 'UH-60', 'UH-60', '90-10226', 'N326HM', 'AIRWORTHY', 2239.0, 1433, 1433, DATE '2026-12-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-227', 'Bell 212', 'Bell 212', '70-10227', 'N327HM', 'AIRWORTHY', 2275.4, 1599, 1599, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-228', 'UH-60', 'UH-60', '90-10228', 'N328HM', 'GROUNDED', 3386.0, 2373, 2373, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-229', 'UH-60', 'UH-60', '90-10229', 'N329HM', 'AIRWORTHY', 2887.1, 1842, 1842, DATE '2027-02-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-230', 'UH-60', 'UH-60', '90-10230', 'N330HM', 'AIRWORTHY', 1171.9, 781, 781, DATE '2026-12-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-231', 'UH-60', 'UH-60', '90-10231', 'N331HM', 'RETIRED', 756.0, 523, 523, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-232', 'Bell 212', 'Bell 212', '70-10232', 'N332HM', 'AIRWORTHY', 240.7, 176, 176, DATE '2027-04-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-233', 'CH-47F', 'CH-47F', '87-10233', 'N333HM', 'AIRWORTHY', 1636.1, 1210, 1210, DATE '2026-12-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-234', 'AH-64', 'AH-64', '86-10234', 'N334HM', 'AIRWORTHY', 3435.4, 2423, 2423, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-235', 'UH-60', 'UH-60', '90-10235', 'N335HM', 'AIRWORTHY', 1986.2, 1464, 1464, DATE '2027-01-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-236', 'UH-60', 'UH-60', '90-10236', 'N336HM', 'AIRWORTHY', 3996.2, 2431, 2431, DATE '2027-06-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-237', 'CH-47F', 'CH-47F', '87-10237', 'N337HM', 'AIRWORTHY', 1787.5, 1181, 1181, DATE '2027-04-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-238', 'CH-47F', 'CH-47F', '87-10238', 'N338HM', 'IN_MAINTENANCE', 803.0, 505, 505, DATE '2027-06-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-239', 'UH-60', 'UH-60', '90-10239', 'N339HM', 'AIRWORTHY', 2294.7, 1423, 1423, DATE '2027-04-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-240', 'UH-60', 'UH-60', '90-10240', 'N340HM', 'AIRWORTHY', 3505.1, 2266, 2266, DATE '2027-02-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-241', 'UH-60', 'UH-60', '90-10241', 'N341HM', 'GROUNDED', 3290.8, 2001, 2001, DATE '2027-03-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-242', 'UH-60', 'UH-60', '90-10242', 'N342HM', 'AIRWORTHY', 165.4, 116, 116, DATE '2027-03-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-243', 'UH-60', 'UH-60', '90-10243', 'N343HM', 'AIRWORTHY', 2296.0, 1636, 1636, DATE '2027-03-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-244', 'UH-60', 'UH-60', '90-10244', 'N344HM', 'GROUNDED', 553.7, 361, 361, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-245', 'UH-60', 'UH-60', '90-10245', 'N345HM', 'RETIRED', 2311.0, 1450, 1450, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-246', 'CH-47F', 'CH-47F', '87-10246', 'N346HM', 'AIRWORTHY', 1376.8, 962, 962, DATE '2026-12-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-247', 'UH-60', 'UH-60', '90-10247', 'N347HM', 'AIRWORTHY', 3063.7, 2285, 2285, DATE '2027-02-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-248', 'AH-64', 'AH-64', '86-10248', 'N348HM', 'AIRWORTHY', 1094.7, 810, 810, DATE '2027-04-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-249', 'UH-60', 'UH-60', '90-10249', 'N349HM', 'AIRWORTHY', 2551.5, 1779, 1779, DATE '2026-12-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-250', 'UH-60', 'UH-60', '90-10250', 'N350HM', 'AIRWORTHY', 2638.4, 1866, 1866, DATE '2027-02-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-251', 'CH-47F', 'CH-47F', '87-10251', 'N351HM', 'AIRWORTHY', 522.1, 337, 337, DATE '2026-12-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-252', 'Bell 212', 'Bell 212', '70-10252', 'N352HM', 'AIRWORTHY', 1307.3, 948, 948, DATE '2027-05-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-253', 'UH-60', 'UH-60', '90-10253', 'N353HM', 'AIRWORTHY', 3515.1, 2229, 2229, DATE '2027-01-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-254', 'CH-47F', 'CH-47F', '87-10254', 'N354HM', 'AIRWORTHY', 2491.7, 1711, 1711, DATE '2026-12-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-255', 'UH-60', 'UH-60', '90-10255', 'N355HM', 'AIRWORTHY', 3052.3, 2049, 2049, DATE '2027-03-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-256', 'CH-47F', 'CH-47F', '87-10256', 'N356HM', 'IN_MAINTENANCE', 767.2, 527, 527, DATE '2027-05-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-257', 'CH-47F', 'CH-47F', '87-10257', 'N357HM', 'IN_MAINTENANCE', 1806.7, 1349, 1349, DATE '2027-04-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-258', 'UH-60', 'UH-60', '90-10258', 'N358HM', 'AIRWORTHY', 1002.7, 671, 671, DATE '2027-06-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-259', 'UH-60', 'UH-60', '90-10259', 'N359HM', 'AIRWORTHY', 649.3, 411, 411, DATE '2027-04-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-260', 'AH-64', 'AH-64', '86-10260', 'N360HM', 'AIRWORTHY', 3499.6, 2162, 2162, DATE '2027-06-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-261', 'UH-60', 'UH-60', '90-10261', 'N361HM', 'AIRWORTHY', 3198.9, 2117, 2117, DATE '2026-12-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-262', 'AH-64', 'AH-64', '86-10262', 'N362HM', 'AIRWORTHY', 2219.8, 1624, 1624, DATE '2026-12-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-263', 'UH-60', 'UH-60', '90-10263', 'N363HM', 'AIRWORTHY', 2760.8, 1862, 1862, DATE '2027-01-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-264', 'UH-60', 'UH-60', '90-10264', 'N364HM', 'GROUNDED', 3232.2, 2285, 2285, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-265', 'CH-47F', 'CH-47F', '87-10265', 'N365HM', 'AIRWORTHY', 2197.1, 1492, 1492, DATE '2027-04-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-266', 'UH-60', 'UH-60', '90-10266', 'N366HM', 'AIRWORTHY', 2481.2, 1788, 1788, DATE '2026-12-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-267', 'UH-60', 'UH-60', '90-10267', 'N367HM', 'GROUNDED', 3481.7, 2326, 2326, DATE '2027-01-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-268', 'CH-47F', 'CH-47F', '87-10268', 'N368HM', 'AIRWORTHY', 143.4, 88, 88, DATE '2027-03-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-269', 'UH-60', 'UH-60', '90-10269', 'N369HM', 'AIRWORTHY', 2115.9, 1543, 1543, DATE '2027-02-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-270', 'UH-60', 'UH-60', '90-10270', 'N370HM', 'IN_MAINTENANCE', 2687.7, 1681, 1681, DATE '2027-05-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-271', 'UH-60', 'UH-60', '90-10271', 'N371HM', 'AIRWORTHY', 2096.8, 1424, 1424, DATE '2026-12-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-272', 'AH-64', 'AH-64', '86-10272', 'N372HM', 'AIRWORTHY', 3811.7, 2689, 2689, DATE '2027-06-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-273', 'UH-60', 'UH-60', '90-10273', 'N373HM', 'AIRWORTHY', 3676.9, 2274, 2274, DATE '2027-03-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-274', 'UH-60', 'UH-60', '90-10274', 'N374HM', 'AIRWORTHY', 986.8, 738, 738, DATE '2027-01-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-275', 'UH-60', 'UH-60', '90-10275', 'N375HM', 'AIRWORTHY', 1554.0, 1147, 1147, DATE '2027-02-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-276', 'UH-60', 'UH-60', '90-10276', 'N376HM', 'IN_MAINTENANCE', 1375.0, 963, 963, DATE '2027-02-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-277', 'CH-47F', 'CH-47F', '87-10277', 'N377HM', 'AIRWORTHY', 1617.4, 1055, 1055, DATE '2027-01-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-278', 'UH-60', 'UH-60', '90-10278', 'N378HM', 'AIRWORTHY', 1700.9, 1141, 1141, DATE '2026-12-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-279', 'CH-47F', 'CH-47F', '87-10279', 'N379HM', 'AIRWORTHY', 1748.4, 1189, 1189, DATE '2026-12-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-280', 'CH-47F', 'CH-47F', '87-10280', 'N380HM', 'AIRWORTHY', 3774.1, 2353, 2353, DATE '2027-04-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-281', 'CH-47F', 'CH-47F', '87-10281', 'N381HM', 'AIRWORTHY', 799.0, 486, 486, DATE '2027-06-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-282', 'UH-60', 'UH-60', '90-10282', 'N382HM', 'GROUNDED', 1072.4, 722, 722, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-283', 'UH-60', 'UH-60', '90-10283', 'N383HM', 'AIRWORTHY', 3471.7, 2088, 2088, DATE '2027-02-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-284', 'AH-64', 'AH-64', '86-10284', 'N384HM', 'AIRWORTHY', 1546.3, 1127, 1127, DATE '2027-03-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-285', 'UH-60', 'UH-60', '90-10285', 'N385HM', 'GROUNDED', 2103.6, 1482, 1482, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-286', 'CH-47F', 'CH-47F', '87-10286', 'N386HM', 'AIRWORTHY', 503.7, 364, 364, DATE '2027-01-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-287', 'UH-60', 'UH-60', '90-10287', 'N387HM', 'GROUNDED', 2071.5, 1407, 1407, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-288', 'AH-64', 'AH-64', '86-10288', 'N388HM', 'AIRWORTHY', 1642.8, 1184, 1184, DATE '2027-05-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-289', 'CH-47F', 'CH-47F', '87-10289', 'N389HM', 'AIRWORTHY', 3040.9, 2088, 2088, DATE '2027-02-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-290', 'CH-47F', 'CH-47F', '87-10290', 'N390HM', 'AIRWORTHY', 2493.9, 1861, 1861, DATE '2026-12-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-291', 'UH-60', 'UH-60', '90-10291', 'N391HM', 'RETIRED', 3001.0, 2128, 2128, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-292', 'UH-60', 'UH-60', '90-10292', 'N392HM', 'AIRWORTHY', 1223.1, 901, 901, DATE '2027-02-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-293', 'UH-60', 'UH-60', '90-10293', 'N393HM', 'AIRWORTHY', 1934.2, 1376, 1376, DATE '2027-06-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-294', 'Bell 212', 'Bell 212', '70-10294', 'N394HM', 'AIRWORTHY', 3069.3, 2253, 2253, DATE '2027-05-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-295', 'AH-64', 'AH-64', '86-10295', 'N395HM', 'AIRWORTHY', 1528.7, 1085, 1085, DATE '2027-06-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-296', 'UH-60', 'UH-60', '90-10296', 'N396HM', 'AIRWORTHY', 1768.8, 1300, 1300, DATE '2027-05-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-297', 'CH-47F', 'CH-47F', '87-10297', 'N397HM', 'AIRWORTHY', 3606.6, 2464, 2464, DATE '2027-06-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-298', 'UH-60', 'UH-60', '90-10298', 'N398HM', 'AIRWORTHY', 1543.3, 988, 988, DATE '2027-01-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-299', 'AH-64', 'AH-64', '86-10299', 'N399HM', 'AIRWORTHY', 1101.4, 708, 708, DATE '2027-01-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-300', 'UH-60', 'UH-60', '90-10300', 'N400HM', 'IN_MAINTENANCE', 3745.3, 2610, 2610, DATE '2026-12-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-301', 'UH-60', 'UH-60', '90-10301', 'N401HM', 'AIRWORTHY', 3343.1, 2420, 2420, DATE '2027-06-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-302', 'AH-64', 'AH-64', '86-10302', 'N402HM', 'AIRWORTHY', 2087.7, 1407, 1407, DATE '2027-03-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-303', 'UH-60', 'UH-60', '90-10303', 'N403HM', 'AIRWORTHY', 2872.1, 1888, 1888, DATE '2027-03-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-304', 'UH-60', 'UH-60', '90-10304', 'N404HM', 'AIRWORTHY', 2237.4, 1532, 1532, DATE '2027-01-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-305', 'CH-47F', 'CH-47F', '87-10305', 'N405HM', 'AIRWORTHY', 485.3, 358, 358, DATE '2026-12-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-306', 'UH-60', 'UH-60', '90-10306', 'N406HM', 'AIRWORTHY', 2516.9, 1579, 1579, DATE '2027-05-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-307', 'CH-47F', 'CH-47F', '87-10307', 'N407HM', 'AIRWORTHY', 3760.5, 2368, 2368, DATE '2027-04-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-308', 'UH-60', 'UH-60', '90-10308', 'N408HM', 'AIRWORTHY', 2625.1, 1768, 1768, DATE '2027-05-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-309', 'UH-60', 'UH-60', '90-10309', 'N409HM', 'AIRWORTHY', 1707.1, 1222, 1222, DATE '2027-04-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-310', 'UH-60', 'UH-60', '90-10310', 'N410HM', 'RETIRED', 3710.1, 2514, 2514, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-311', 'UH-60', 'UH-60', '90-10311', 'N411HM', 'IN_MAINTENANCE', 3005.5, 1984, 1984, DATE '2027-05-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-312', 'CH-47F', 'CH-47F', '87-10312', 'N412HM', 'AIRWORTHY', 1851.8, 1158, 1158, DATE '2027-06-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-313', 'UH-60', 'UH-60', '90-10313', 'N413HM', 'IN_MAINTENANCE', 377.0, 234, 234, DATE '2027-03-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-314', 'Bell 212', 'Bell 212', '70-10314', 'N414HM', 'AIRWORTHY', 3743.8, 2270, 2270, DATE '2027-03-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-315', 'Bell 212', 'Bell 212', '70-10315', 'N415HM', 'AIRWORTHY', 1148.2, 787, 787, DATE '2027-03-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-316', 'CH-47F', 'CH-47F', '87-10316', 'N416HM', 'AIRWORTHY', 2419.6, 1797, 1797, DATE '2027-02-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-317', 'UH-60', 'UH-60', '90-10317', 'N417HM', 'AIRWORTHY', 953.5, 623, 623, DATE '2027-02-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-318', 'UH-60', 'UH-60', '90-10318', 'N418HM', 'AIRWORTHY', 1454.2, 907, 907, DATE '2027-01-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-319', 'CH-47F', 'CH-47F', '87-10319', 'N419HM', 'GROUNDED', 1200.5, 739, 739, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-320', 'UH-60', 'UH-60', '90-10320', 'N420HM', 'AIRWORTHY', 1167.1, 706, 706, DATE '2027-02-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-321', 'UH-60', 'UH-60', '90-10321', 'N421HM', 'IN_MAINTENANCE', 261.6, 190, 190, DATE '2027-03-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-322', 'UH-60', 'UH-60', '90-10322', 'N422HM', 'AIRWORTHY', 1357.6, 1000, 1000, DATE '2027-01-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-323', 'UH-60', 'UH-60', '90-10323', 'N423HM', 'AIRWORTHY', 1338.0, 902, 902, DATE '2027-04-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-324', 'UH-60', 'UH-60', '90-10324', 'N424HM', 'AIRWORTHY', 652.6, 468, 468, DATE '2027-01-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-325', 'CH-47F', 'CH-47F', '87-10325', 'N425HM', 'AIRWORTHY', 1860.5, 1352, 1352, DATE '2027-05-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-326', 'UH-60', 'UH-60', '90-10326', 'N426HM', 'AIRWORTHY', 2677.1, 1736, 1736, DATE '2027-01-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-327', 'UH-60', 'UH-60', '90-10327', 'N427HM', 'GROUNDED', 3365.4, 2205, 2205, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-328', 'AH-64', 'AH-64', '86-10328', 'N428HM', 'AIRWORTHY', 1032.2, 769, 769, DATE '2027-06-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-329', 'UH-60', 'UH-60', '90-10329', 'N429HM', 'AIRWORTHY', 123.7, 81, 81, DATE '2027-06-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-330', 'AH-64', 'AH-64', '86-10330', 'N430HM', 'AIRWORTHY', 3883.4, 2439, 2439, DATE '2027-04-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-331', 'AH-64', 'AH-64', '86-10331', 'N431HM', 'AIRWORTHY', 2870.7, 1980, 1980, DATE '2027-05-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-332', 'UH-60', 'UH-60', '90-10332', 'N432HM', 'AIRWORTHY', 3067.8, 2172, 2172, DATE '2027-06-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-333', 'UH-60', 'UH-60', '90-10333', 'N433HM', 'GROUNDED', 926.2, 668, 668, DATE '2027-01-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-334', 'UH-60', 'UH-60', '90-10334', 'N434HM', 'AIRWORTHY', 3099.9, 1881, 1881, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-335', 'CH-47F', 'CH-47F', '87-10335', 'N435HM', 'AIRWORTHY', 527.9, 334, 334, DATE '2027-03-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-336', 'CH-47F', 'CH-47F', '87-10336', 'N436HM', 'GROUNDED', 3559.4, 2595, 2595, DATE '2027-06-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-337', 'CH-47F', 'CH-47F', '87-10337', 'N437HM', 'AIRWORTHY', 2671.0, 1723, 1723, DATE '2027-04-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-338', 'AH-64', 'AH-64', '86-10338', 'N438HM', 'AIRWORTHY', 1713.8, 1036, 1036, DATE '2027-03-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-339', 'AH-64', 'AH-64', '86-10339', 'N439HM', 'AIRWORTHY', 3573.6, 2658, 2658, DATE '2027-03-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-340', 'UH-60', 'UH-60', '90-10340', 'N440HM', 'AIRWORTHY', 1456.7, 1057, 1057, DATE '2027-05-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-341', 'CH-47F', 'CH-47F', '87-10341', 'N441HM', 'AIRWORTHY', 1776.0, 1174, 1174, DATE '2027-05-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-342', 'UH-60', 'UH-60', '90-10342', 'N442HM', 'IN_MAINTENANCE', 3161.4, 2154, 2154, DATE '2026-12-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-343', 'UH-60', 'UH-60', '90-10343', 'N443HM', 'AIRWORTHY', 1045.7, 754, 754, DATE '2026-12-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-344', 'UH-60', 'UH-60', '90-10344', 'N444HM', 'GROUNDED', 786.7, 514, 514, DATE '2026-12-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-345', 'Bell 212', 'Bell 212', '70-10345', 'N445HM', 'IN_MAINTENANCE', 3950.4, 2802, 2802, DATE '2026-12-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-346', 'UH-60', 'UH-60', '90-10346', 'N446HM', 'AIRWORTHY', 715.5, 527, 527, DATE '2027-03-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-347', 'UH-60', 'UH-60', '90-10347', 'N447HM', 'AIRWORTHY', 302.6, 200, 200, DATE '2027-05-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-348', 'CH-47F', 'CH-47F', '87-10348', 'N448HM', 'AIRWORTHY', 3621.6, 2598, 2598, DATE '2027-01-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-349', 'CH-47F', 'CH-47F', '87-10349', 'N449HM', 'AIRWORTHY', 3394.8, 2276, 2276, DATE '2026-12-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-350', 'UH-60', 'UH-60', '90-10350', 'N450HM', 'AIRWORTHY', 2562.3, 1820, 1820, DATE '2027-05-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-351', 'UH-60', 'UH-60', '90-10351', 'N451HM', 'GROUNDED', 3044.2, 2030, 2030, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-352', 'UH-60', 'UH-60', '90-10352', 'N452HM', 'IN_MAINTENANCE', 1835.1, 1227, 1227, DATE '2027-06-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-353', 'UH-60', 'UH-60', '90-10353', 'N453HM', 'AIRWORTHY', 1118.4, 792, 792, DATE '2027-03-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-354', 'UH-60', 'UH-60', '90-10354', 'N454HM', 'AIRWORTHY', 3325.1, 2354, 2354, DATE '2027-02-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-355', 'UH-60', 'UH-60', '90-10355', 'N455HM', 'AIRWORTHY', 543.3, 358, 358, DATE '2027-03-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-356', 'UH-60', 'UH-60', '90-10356', 'N456HM', 'AIRWORTHY', 1944.2, 1222, 1222, DATE '2027-01-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-357', 'UH-60', 'UH-60', '90-10357', 'N457HM', 'AIRWORTHY', 625.1, 391, 391, DATE '2027-02-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-358', 'UH-60', 'UH-60', '90-10358', 'N458HM', 'AIRWORTHY', 1911.0, 1339, 1339, DATE '2027-02-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-359', 'CH-47F', 'CH-47F', '87-10359', 'N459HM', 'AIRWORTHY', 3104.4, 1872, 1872, DATE '2027-01-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-360', 'UH-60', 'UH-60', '90-10360', 'N460HM', 'AIRWORTHY', 3020.0, 1821, 1821, DATE '2027-04-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-361', 'UH-60', 'UH-60', '90-10361', 'N461HM', 'AIRWORTHY', 2081.6, 1456, 1456, DATE '2027-05-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-362', 'UH-60', 'UH-60', '90-10362', 'N462HM', 'AIRWORTHY', 1097.0, 790, 790, DATE '2027-04-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-363', 'UH-60', 'UH-60', '90-10363', 'N463HM', 'AIRWORTHY', 2057.5, 1473, 1473, DATE '2027-01-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-364', 'Bell 212', 'Bell 212', '70-10364', 'N464HM', 'AIRWORTHY', 3483.0, 2199, 2199, DATE '2027-02-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-365', 'UH-60', 'UH-60', '90-10365', 'N465HM', 'AIRWORTHY', 3528.3, 2341, 2341, DATE '2027-03-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-366', 'UH-60', 'UH-60', '90-10366', 'N466HM', 'AIRWORTHY', 433.9, 273, 273, DATE '2027-04-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-367', 'UH-60', 'UH-60', '90-10367', 'N467HM', 'AIRWORTHY', 1198.0, 888, 888, DATE '2027-04-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-368', 'UH-60', 'UH-60', '90-10368', 'N468HM', 'RETIRED', 1146.3, 802, 802, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-369', 'UH-60', 'UH-60', '90-10369', 'N469HM', 'AIRWORTHY', 986.4, 736, 736, DATE '2027-01-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-370', 'UH-60', 'UH-60', '90-10370', 'N470HM', 'AIRWORTHY', 1628.4, 1151, 1151, DATE '2026-12-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-371', 'UH-60', 'UH-60', '90-10371', 'N471HM', 'AIRWORTHY', 3136.7, 2068, 2068, DATE '2027-05-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-372', 'Bell 212', 'Bell 212', '70-10372', 'N472HM', 'IN_MAINTENANCE', 1334.9, 998, 998, DATE '2027-03-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-373', 'UH-60', 'UH-60', '90-10373', 'N473HM', 'AIRWORTHY', 2168.8, 1375, 1375, DATE '2027-04-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-374', 'CH-47F', 'CH-47F', '87-10374', 'N474HM', 'RETIRED', 1366.4, 933, 933, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-375', 'UH-60', 'UH-60', '90-10375', 'N475HM', 'AIRWORTHY', 1164.2, 823, 823, DATE '2027-06-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-376', 'Bell 212', 'Bell 212', '70-10376', 'N476HM', 'AIRWORTHY', 1186.1, 871, 871, DATE '2027-03-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-377', 'CH-47F', 'CH-47F', '87-10377', 'N477HM', 'AIRWORTHY', 120.4, 73, 73, DATE '2027-02-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-378', 'Bell 212', 'Bell 212', '70-10378', 'N478HM', 'AIRWORTHY', 3127.5, 2226, 2226, DATE '2027-04-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-379', 'CH-47F', 'CH-47F', '87-10379', 'N479HM', 'IN_MAINTENANCE', 2895.5, 1875, 1875, DATE '2027-04-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-380', 'AH-64', 'AH-64', '86-10380', 'N480HM', 'AIRWORTHY', 3002.4, 1807, 1807, DATE '2027-03-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-381', 'UH-60', 'UH-60', '90-10381', 'N481HM', 'IN_MAINTENANCE', 3527.6, 2254, 2254, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-382', 'UH-60', 'UH-60', '90-10382', 'N482HM', 'AIRWORTHY', 3323.1, 2158, 2158, DATE '2027-02-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-383', 'UH-60', 'UH-60', '90-10383', 'N483HM', 'AIRWORTHY', 1416.4, 1059, 1059, DATE '2027-01-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-384', 'UH-60', 'UH-60', '90-10384', 'N484HM', 'AIRWORTHY', 343.2, 227, 227, DATE '2027-05-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-385', 'CH-47F', 'CH-47F', '87-10385', 'N485HM', 'AIRWORTHY', 3633.5, 2300, 2300, DATE '2027-04-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-386', 'CH-47F', 'CH-47F', '87-10386', 'N486HM', 'AIRWORTHY', 349.6, 225, 225, DATE '2027-06-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-387', 'UH-60', 'UH-60', '90-10387', 'N487HM', 'RETIRED', 3300.2, 2008, 2008, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-388', 'UH-60', 'UH-60', '90-10388', 'N488HM', 'AIRWORTHY', 618.9, 430, 430, DATE '2026-12-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-389', 'UH-60', 'UH-60', '90-10389', 'N489HM', 'AIRWORTHY', 2260.4, 1411, 1411, DATE '2026-12-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-390', 'UH-60', 'UH-60', '90-10390', 'N490HM', 'AIRWORTHY', 1123.5, 754, 754, DATE '2026-12-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-391', 'UH-60', 'UH-60', '90-10391', 'N491HM', 'AIRWORTHY', 2086.6, 1471, 1471, DATE '2027-06-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-392', 'UH-60', 'UH-60', '90-10392', 'N492HM', 'AIRWORTHY', 2488.8, 1580, 1580, DATE '2027-01-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-393', 'UH-60', 'UH-60', '90-10393', 'N493HM', 'IN_MAINTENANCE', 1473.2, 1030, 1030, DATE '2027-04-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-394', 'UH-60', 'UH-60', '90-10394', 'N494HM', 'AIRWORTHY', 1407.3, 845, 845, DATE '2027-04-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-395', 'Bell 212', 'Bell 212', '70-10395', 'N495HM', 'AIRWORTHY', 2213.9, 1383, 1383, DATE '2027-06-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-396', 'UH-60', 'UH-60', '90-10396', 'N496HM', 'AIRWORTHY', 2667.9, 1623, 1623, DATE '2026-12-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-397', 'UH-60', 'UH-60', '90-10397', 'N497HM', 'AIRWORTHY', 1519.5, 979, 979, DATE '2026-12-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-398', 'UH-60', 'UH-60', '90-10398', 'N498HM', 'IN_MAINTENANCE', 3813.5, 2404, 2404, DATE '2027-01-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-399', 'AH-64', 'AH-64', '86-10399', 'N499HM', 'AIRWORTHY', 624.6, 382, 382, DATE '2027-05-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-400', 'UH-60', 'UH-60', '90-10400', 'N500HM', 'RETIRED', 1865.8, 1138, 1138, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-401', 'CH-47F', 'CH-47F', '87-10401', 'N501HM', 'AIRWORTHY', 1074.3, 719, 719, DATE '2027-02-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-402', 'UH-60', 'UH-60', '90-10402', 'N502HM', 'AIRWORTHY', 2172.8, 1336, 1336, DATE '2027-01-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-403', 'UH-60', 'UH-60', '90-10403', 'N503HM', 'AIRWORTHY', 2891.9, 1742, 1742, DATE '2027-03-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-404', 'UH-60', 'UH-60', '90-10404', 'N504HM', 'AIRWORTHY', 3570.4, 2423, 2423, DATE '2027-01-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-405', 'CH-47F', 'CH-47F', '87-10405', 'N505HM', 'AIRWORTHY', 711.7, 452, 452, DATE '2027-06-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-406', 'UH-60', 'UH-60', '90-10406', 'N506HM', 'IN_MAINTENANCE', 3827.8, 2547, 2547, DATE '2026-12-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-407', 'CH-47F', 'CH-47F', '87-10407', 'N507HM', 'IN_MAINTENANCE', 3173.8, 2042, 2042, DATE '2026-12-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-408', 'AH-64', 'AH-64', '86-10408', 'N508HM', 'RETIRED', 2833.6, 2073, 2073, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-409', 'UH-60', 'UH-60', '90-10409', 'N509HM', 'AIRWORTHY', 2251.8, 1393, 1393, DATE '2027-03-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-410', 'UH-60', 'UH-60', '90-10410', 'N510HM', 'AIRWORTHY', 2892.7, 2061, 2061, DATE '2026-12-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-411', 'AH-64', 'AH-64', '86-10411', 'N511HM', 'AIRWORTHY', 2148.0, 1426, 1426, DATE '2027-05-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-412', 'CH-47F', 'CH-47F', '87-10412', 'N512HM', 'AIRWORTHY', 708.9, 497, 497, DATE '2026-12-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-413', 'AH-64', 'AH-64', '86-10413', 'N513HM', 'AIRWORTHY', 1716.0, 1060, 1060, DATE '2027-01-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-414', 'AH-64', 'AH-64', '86-10414', 'N514HM', 'RETIRED', 1983.5, 1287, 1287, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-415', 'AH-64', 'AH-64', '86-10415', 'N515HM', 'AIRWORTHY', 2408.8, 1522, 1522, DATE '2026-12-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-416', 'UH-60', 'UH-60', '90-10416', 'N516HM', 'AIRWORTHY', 2191.5, 1550, 1550, DATE '2027-02-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-417', 'UH-60', 'UH-60', '90-10417', 'N517HM', 'AIRWORTHY', 3131.5, 2200, 2200, DATE '2026-12-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-418', 'CH-47F', 'CH-47F', '87-10418', 'N518HM', 'RETIRED', 3751.4, 2299, 2299, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-419', 'CH-47F', 'CH-47F', '87-10419', 'N519HM', 'AIRWORTHY', 3491.1, 2592, 2592, DATE '2027-01-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-420', 'UH-60', 'UH-60', '90-10420', 'N520HM', 'AIRWORTHY', 3624.6, 2444, 2444, DATE '2027-01-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-421', 'UH-60', 'UH-60', '90-10421', 'N521HM', 'AIRWORTHY', 191.4, 137, 137, DATE '2027-03-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-422', 'AH-64', 'AH-64', '86-10422', 'N522HM', 'GROUNDED', 2591.8, 1756, 1756, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-423', 'CH-47F', 'CH-47F', '87-10423', 'N523HM', 'AIRWORTHY', 1437.4, 1027, 1027, DATE '2027-03-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-424', 'UH-60', 'UH-60', '90-10424', 'N524HM', 'AIRWORTHY', 3702.1, 2466, 2466, DATE '2027-06-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-425', 'CH-47F', 'CH-47F', '87-10425', 'N525HM', 'AIRWORTHY', 606.5, 451, 451, DATE '2027-02-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-426', 'Bell 212', 'Bell 212', '70-10426', 'N526HM', 'AIRWORTHY', 2067.8, 1480, 1480, DATE '2027-05-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-427', 'UH-60', 'UH-60', '90-10427', 'N527HM', 'RETIRED', 1464.9, 1059, 1059, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-428', 'CH-47F', 'CH-47F', '87-10428', 'N528HM', 'AIRWORTHY', 2299.7, 1596, 1596, DATE '2027-05-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-429', 'CH-47F', 'CH-47F', '87-10429', 'N529HM', 'IN_MAINTENANCE', 1298.0, 847, 847, DATE '2027-06-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-430', 'AH-64', 'AH-64', '86-10430', 'N530HM', 'AIRWORTHY', 397.2, 267, 267, DATE '2027-01-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-431', 'AH-64', 'AH-64', '86-10431', 'N531HM', 'AIRWORTHY', 2481.8, 1717, 1717, DATE '2027-06-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-432', 'Bell 212', 'Bell 212', '70-10432', 'N532HM', 'GROUNDED', 2396.3, 1520, 1520, DATE '2026-12-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-433', 'UH-60', 'UH-60', '90-10433', 'N533HM', 'AIRWORTHY', 1890.7, 1409, 1409, DATE '2027-04-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-434', 'UH-60', 'UH-60', '90-10434', 'N534HM', 'AIRWORTHY', 832.1, 541, 541, DATE '2026-12-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-435', 'UH-60', 'UH-60', '90-10435', 'N535HM', 'RETIRED', 2142.3, 1578, 1578, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-436', 'UH-60', 'UH-60', '90-10436', 'N536HM', 'AIRWORTHY', 929.1, 612, 612, DATE '2027-06-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-437', 'CH-47F', 'CH-47F', '87-10437', 'N537HM', 'RETIRED', 341.6, 214, 214, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-438', 'CH-47F', 'CH-47F', '87-10438', 'N538HM', 'AIRWORTHY', 2567.7, 1555, 1555, DATE '2027-04-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-439', 'UH-60', 'UH-60', '90-10439', 'N539HM', 'AIRWORTHY', 388.0, 266, 266, DATE '2027-03-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-440', 'CH-47F', 'CH-47F', '87-10440', 'N540HM', 'AIRWORTHY', 1877.7, 1242, 1242, DATE '2026-12-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-441', 'UH-60', 'UH-60', '90-10441', 'N541HM', 'AIRWORTHY', 2780.8, 2050, 2050, DATE '2026-12-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-442', 'AH-64', 'AH-64', '86-10442', 'N542HM', 'AIRWORTHY', 2796.0, 2027, 2027, DATE '2027-06-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-443', 'CH-47F', 'CH-47F', '87-10443', 'N543HM', 'IN_MAINTENANCE', 1379.6, 942, 942, DATE '2027-04-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-444', 'CH-47F', 'CH-47F', '87-10444', 'N544HM', 'AIRWORTHY', 3327.6, 2465, 2465, DATE '2027-03-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-445', 'UH-60', 'UH-60', '90-10445', 'N545HM', 'AIRWORTHY', 1940.5, 1265, 1265, DATE '2027-01-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-446', 'UH-60', 'UH-60', '90-10446', 'N546HM', 'IN_MAINTENANCE', 543.9, 378, 378, DATE '2027-01-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-447', 'UH-60', 'UH-60', '90-10447', 'N547HM', 'AIRWORTHY', 3685.6, 2732, 2732, DATE '2027-03-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-448', 'CH-47F', 'CH-47F', '87-10448', 'N548HM', 'IN_MAINTENANCE', 2977.0, 2076, 2076, DATE '2026-12-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-449', 'UH-60', 'UH-60', '90-10449', 'N549HM', 'AIRWORTHY', 3044.8, 2155, 2155, DATE '2027-01-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-450', 'UH-60', 'UH-60', '90-10450', 'N550HM', 'IN_MAINTENANCE', 1975.8, 1394, 1394, DATE '2027-01-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-451', 'Bell 212', 'Bell 212', '70-10451', 'N551HM', 'IN_MAINTENANCE', 1043.6, 639, 639, DATE '2027-06-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-452', 'UH-60', 'UH-60', '90-10452', 'N552HM', 'AIRWORTHY', 513.0, 341, 341, DATE '2026-12-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-453', 'CH-47F', 'CH-47F', '87-10453', 'N553HM', 'AIRWORTHY', 3383.6, 2163, 2163, DATE '2027-01-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-454', 'UH-60', 'UH-60', '90-10454', 'N554HM', 'AIRWORTHY', 1762.9, 1264, 1264, DATE '2027-06-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-455', 'UH-60', 'UH-60', '90-10455', 'N555HM', 'AIRWORTHY', 942.7, 588, 588, DATE '2026-12-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-456', 'CH-47F', 'CH-47F', '87-10456', 'N556HM', 'AIRWORTHY', 796.8, 583, 583, DATE '2027-06-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-457', 'CH-47F', 'CH-47F', '87-10457', 'N557HM', 'AIRWORTHY', 3000.3, 1828, 1828, DATE '2027-04-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-458', 'UH-60', 'UH-60', '90-10458', 'N558HM', 'IN_MAINTENANCE', 3727.5, 2495, 2495, DATE '2027-06-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-459', 'UH-60', 'UH-60', '90-10459', 'N559HM', 'AIRWORTHY', 3880.9, 2821, 2821, DATE '2027-02-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-460', 'UH-60', 'UH-60', '90-10460', 'N560HM', 'AIRWORTHY', 1621.9, 1037, 1037, DATE '2027-06-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-461', 'CH-47F', 'CH-47F', '87-10461', 'N561HM', 'IN_MAINTENANCE', 3532.4, 2258, 2258, DATE '2027-01-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-462', 'UH-60', 'UH-60', '90-10462', 'N562HM', 'AIRWORTHY', 3414.6, 2452, 2452, DATE '2027-01-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-463', 'Bell 212', 'Bell 212', '70-10463', 'N563HM', 'IN_MAINTENANCE', 1745.4, 1243, 1243, DATE '2027-01-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-464', 'UH-60', 'UH-60', '90-10464', 'N564HM', 'AIRWORTHY', 2559.5, 1744, 1744, DATE '2027-04-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-465', 'CH-47F', 'CH-47F', '87-10465', 'N565HM', 'AIRWORTHY', 2288.5, 1525, 1525, DATE '2026-12-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-466', 'UH-60', 'UH-60', '90-10466', 'N566HM', 'AIRWORTHY', 2205.0, 1388, 1388, DATE '2027-02-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-467', 'CH-47F', 'CH-47F', '87-10467', 'N567HM', 'AIRWORTHY', 1676.5, 1242, 1242, DATE '2027-01-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-468', 'AH-64', 'AH-64', '86-10468', 'N568HM', 'AIRWORTHY', 3655.5, 2690, 2690, DATE '2027-06-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-469', 'UH-60', 'UH-60', '90-10469', 'N569HM', 'IN_MAINTENANCE', 497.1, 327, 327, DATE '2026-12-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-470', 'CH-47F', 'CH-47F', '87-10470', 'N570HM', 'AIRWORTHY', 1241.7, 774, 774, DATE '2027-05-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-471', 'CH-47F', 'CH-47F', '87-10471', 'N571HM', 'AIRWORTHY', 3204.5, 1962, 1962, DATE '2027-02-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-472', 'UH-60', 'UH-60', '90-10472', 'N572HM', 'IN_MAINTENANCE', 2234.2, 1427, 1427, DATE '2027-01-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-473', 'UH-60', 'UH-60', '90-10473', 'N573HM', 'AIRWORTHY', 507.5, 314, 314, DATE '2027-06-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-474', 'CH-47F', 'CH-47F', '87-10474', 'N574HM', 'AIRWORTHY', 3098.6, 1914, 1914, DATE '2027-03-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-475', 'UH-60', 'UH-60', '90-10475', 'N575HM', 'AIRWORTHY', 3921.5, 2786, 2786, DATE '2027-06-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-476', 'UH-60', 'UH-60', '90-10476', 'N576HM', 'RETIRED', 540.5, 338, 338, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-477', 'AH-64', 'AH-64', '86-10477', 'N577HM', 'GROUNDED', 1489.9, 982, 982, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-478', 'UH-60', 'UH-60', '90-10478', 'N578HM', 'AIRWORTHY', 1079.3, 799, 799, DATE '2026-12-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-479', 'CH-47F', 'CH-47F', '87-10479', 'N579HM', 'AIRWORTHY', 237.0, 172, 172, DATE '2027-02-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-480', 'UH-60', 'UH-60', '90-10480', 'N580HM', 'IN_MAINTENANCE', 2798.7, 1787, 1787, DATE '2027-06-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-481', 'AH-64', 'AH-64', '86-10481', 'N581HM', 'AIRWORTHY', 3657.7, 2223, 2223, DATE '2027-03-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-482', 'UH-60', 'UH-60', '90-10482', 'N582HM', 'AIRWORTHY', 2812.4, 1995, 1995, DATE '2027-02-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-483', 'AH-64', 'AH-64', '86-10483', 'N583HM', 'AIRWORTHY', 3879.5, 2892, 2892, DATE '2027-05-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-484', 'UH-60', 'UH-60', '90-10484', 'N584HM', 'AIRWORTHY', 3560.3, 2137, 2137, DATE '2027-03-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-485', 'UH-60', 'UH-60', '90-10485', 'N585HM', 'GROUNDED', 741.9, 480, 480, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-486', 'CH-47F', 'CH-47F', '87-10486', 'N586HM', 'IN_MAINTENANCE', 1060.6, 735, 735, DATE '2026-12-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-487', 'CH-47F', 'CH-47F', '87-10487', 'N587HM', 'AIRWORTHY', 2177.0, 1346, 1346, DATE '2026-12-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-488', 'UH-60', 'UH-60', '90-10488', 'N588HM', 'AIRWORTHY', 3939.5, 2581, 2581, DATE '2027-02-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-489', 'AH-64', 'AH-64', '86-10489', 'N589HM', 'AIRWORTHY', 401.9, 245, 245, DATE '2027-01-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-490', 'AH-64', 'AH-64', '86-10490', 'N590HM', 'AIRWORTHY', 3380.3, 2485, 2485, DATE '2026-12-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-491', 'UH-60', 'UH-60', '90-10491', 'N591HM', 'AIRWORTHY', 2992.1, 1839, 1839, DATE '2027-05-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-492', 'CH-47F', 'CH-47F', '87-10492', 'N592HM', 'AIRWORTHY', 2896.4, 1942, 1942, DATE '2027-05-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-493', 'CH-47F', 'CH-47F', '87-10493', 'N593HM', 'AIRWORTHY', 1127.2, 739, 739, DATE '2027-03-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-494', 'CH-47F', 'CH-47F', '87-10494', 'N594HM', 'AIRWORTHY', 3933.1, 2822, 2822, DATE '2027-03-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-495', 'Bell 212', 'Bell 212', '70-10495', 'N595HM', 'AIRWORTHY', 3834.0, 2329, 2329, DATE '2027-04-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-496', 'Bell 212', 'Bell 212', '70-10496', 'N596HM', 'AIRWORTHY', 2714.4, 1843, 1843, DATE '2027-06-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-497', 'UH-60', 'UH-60', '90-10497', 'N597HM', 'RETIRED', 1938.2, 1415, 1415, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-498', 'UH-60', 'UH-60', '90-10498', 'N598HM', 'IN_MAINTENANCE', 1936.6, 1424, 1424, DATE '2027-01-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-499', 'UH-60', 'UH-60', '90-10499', 'N599HM', 'AIRWORTHY', 3312.5, 2474, 2474, DATE '2027-02-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-500', 'UH-60', 'UH-60', '90-10500', 'N600HM', 'AIRWORTHY', 748.8, 525, 525, DATE '2027-05-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-501', 'Bell 212', 'Bell 212', '70-10501', 'N601HM', 'AIRWORTHY', 2825.8, 1854, 1854, DATE '2026-12-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-502', 'CH-47F', 'CH-47F', '87-10502', 'N602HM', 'IN_MAINTENANCE', 560.3, 415, 415, DATE '2027-05-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-503', 'CH-47F', 'CH-47F', '87-10503', 'N603HM', 'IN_MAINTENANCE', 1830.3, 1228, 1228, DATE '2026-12-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-504', 'UH-60', 'UH-60', '90-10504', 'N604HM', 'GROUNDED', 2382.3, 1557, 1557, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-505', 'UH-60', 'UH-60', '90-10505', 'N605HM', 'AIRWORTHY', 556.6, 383, 383, DATE '2027-01-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-506', 'UH-60', 'UH-60', '90-10506', 'N606HM', 'AIRWORTHY', 146.0, 103, 103, DATE '2027-02-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-507', 'UH-60', 'UH-60', '90-10507', 'N607HM', 'AIRWORTHY', 748.6, 554, 554, DATE '2027-05-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-508', 'Bell 212', 'Bell 212', '70-10508', 'N608HM', 'AIRWORTHY', 2213.3, 1499, 1499, DATE '2027-03-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-509', 'UH-60', 'UH-60', '90-10509', 'N609HM', 'IN_MAINTENANCE', 2125.6, 1374, 1374, DATE '2027-04-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-510', 'UH-60', 'UH-60', '90-10510', 'N610HM', 'AIRWORTHY', 2098.5, 1492, 1492, DATE '2027-05-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-511', 'Bell 212', 'Bell 212', '70-10511', 'N611HM', 'AIRWORTHY', 1414.7, 947, 947, DATE '2027-04-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-512', 'CH-47F', 'CH-47F', '87-10512', 'N612HM', 'AIRWORTHY', 2610.1, 1673, 1673, DATE '2027-04-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-513', 'UH-60', 'UH-60', '90-10513', 'N613HM', 'AIRWORTHY', 2973.9, 2209, 2209, DATE '2027-02-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-514', 'UH-60', 'UH-60', '90-10514', 'N614HM', 'AIRWORTHY', 3042.9, 1869, 1869, DATE '2027-06-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-515', 'CH-47F', 'CH-47F', '87-10515', 'N615HM', 'GROUNDED', 701.0, 443, 443, DATE '2026-12-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-516', 'UH-60', 'UH-60', '90-10516', 'N616HM', 'AIRWORTHY', 299.5, 194, 194, DATE '2027-05-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-517', 'UH-60', 'UH-60', '90-10517', 'N617HM', 'AIRWORTHY', 497.6, 347, 347, DATE '2027-01-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-518', 'UH-60', 'UH-60', '90-10518', 'N618HM', 'AIRWORTHY', 373.8, 228, 228, DATE '2026-12-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-519', 'UH-60', 'UH-60', '90-10519', 'N619HM', 'AIRWORTHY', 3678.7, 2487, 2487, DATE '2027-04-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-520', 'Bell 212', 'Bell 212', '70-10520', 'N620HM', 'AIRWORTHY', 2948.0, 2109, 2109, DATE '2026-12-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-521', 'CH-47F', 'CH-47F', '87-10521', 'N621HM', 'AIRWORTHY', 2618.1, 1794, 1794, DATE '2027-03-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-522', 'UH-60', 'UH-60', '90-10522', 'N622HM', 'AIRWORTHY', 3358.5, 2373, 2373, DATE '2027-06-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-523', 'UH-60', 'UH-60', '90-10523', 'N623HM', 'AIRWORTHY', 1773.4, 1125, 1125, DATE '2027-05-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-524', 'UH-60', 'UH-60', '90-10524', 'N624HM', 'AIRWORTHY', 3941.9, 2904, 2904, DATE '2027-05-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-525', 'UH-60', 'UH-60', '90-10525', 'N625HM', 'AIRWORTHY', 1860.4, 1303, 1303, DATE '2027-06-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-526', 'UH-60', 'UH-60', '90-10526', 'N626HM', 'AIRWORTHY', 3227.5, 2108, 2108, DATE '2027-02-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-527', 'UH-60', 'UH-60', '90-10527', 'N627HM', 'RETIRED', 997.9, 706, 706, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-528', 'UH-60', 'UH-60', '90-10528', 'N628HM', 'AIRWORTHY', 1419.2, 948, 948, DATE '2027-02-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-529', 'UH-60', 'UH-60', '90-10529', 'N629HM', 'AIRWORTHY', 2549.5, 1672, 1672, DATE '2027-02-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-530', 'UH-60', 'UH-60', '90-10530', 'N630HM', 'AIRWORTHY', 1103.9, 781, 781, DATE '2027-02-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-531', 'UH-60', 'UH-60', '90-10531', 'N631HM', 'AIRWORTHY', 2912.3, 1888, 1888, DATE '2027-06-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-532', 'UH-60', 'UH-60', '90-10532', 'N632HM', 'AIRWORTHY', 1575.6, 1061, 1061, DATE '2027-04-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-533', 'Bell 212', 'Bell 212', '70-10533', 'N633HM', 'AIRWORTHY', 1639.1, 999, 999, DATE '2027-06-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-534', 'CH-47F', 'CH-47F', '87-10534', 'N634HM', 'AIRWORTHY', 3833.2, 2325, 2325, DATE '2026-12-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-535', 'CH-47F', 'CH-47F', '87-10535', 'N635HM', 'AIRWORTHY', 3376.4, 2153, 2153, DATE '2027-05-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-536', 'UH-60', 'UH-60', '90-10536', 'N636HM', 'AIRWORTHY', 510.0, 375, 375, DATE '2027-01-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-537', 'Bell 212', 'Bell 212', '70-10537', 'N637HM', 'AIRWORTHY', 3432.7, 2309, 2309, DATE '2027-03-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-538', 'UH-60', 'UH-60', '90-10538', 'N638HM', 'AIRWORTHY', 767.2, 518, 518, DATE '2027-04-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-539', 'UH-60', 'UH-60', '90-10539', 'N639HM', 'AIRWORTHY', 1306.1, 871, 871, DATE '2027-05-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-540', 'UH-60', 'UH-60', '90-10540', 'N640HM', 'AIRWORTHY', 2862.3, 1810, 1810, DATE '2027-03-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-541', 'UH-60', 'UH-60', '90-10541', 'N641HM', 'AIRWORTHY', 203.1, 123, 123, DATE '2027-04-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-542', 'UH-60', 'UH-60', '90-10542', 'N642HM', 'AIRWORTHY', 2217.2, 1638, 1638, DATE '2026-12-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-543', 'CH-47F', 'CH-47F', '87-10543', 'N643HM', 'AIRWORTHY', 1287.2, 962, 962, DATE '2027-01-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-544', 'UH-60', 'UH-60', '90-10544', 'N644HM', 'AIRWORTHY', 1726.3, 1211, 1211, DATE '2027-01-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-545', 'CH-47F', 'CH-47F', '87-10545', 'N645HM', 'AIRWORTHY', 2934.1, 1848, 1848, DATE '2027-02-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-546', 'AH-64', 'AH-64', '86-10546', 'N646HM', 'AIRWORTHY', 1638.8, 1228, 1228, DATE '2027-01-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-547', 'UH-60', 'UH-60', '90-10547', 'N647HM', 'GROUNDED', 1787.4, 1258, 1258, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-548', 'UH-60', 'UH-60', '90-10548', 'N648HM', 'AIRWORTHY', 728.1, 475, 475, DATE '2027-01-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-549', 'UH-60', 'UH-60', '90-10549', 'N649HM', 'AIRWORTHY', 319.7, 215, 215, DATE '2027-04-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-550', 'Bell 212', 'Bell 212', '70-10550', 'N650HM', 'AIRWORTHY', 3719.7, 2385, 2385, DATE '2027-01-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-551', 'UH-60', 'UH-60', '90-10551', 'N651HM', 'AIRWORTHY', 678.7, 442, 442, DATE '2027-02-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-552', 'UH-60', 'UH-60', '90-10552', 'N652HM', 'AIRWORTHY', 1934.2, 1397, 1397, DATE '2026-12-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-553', 'AH-64', 'AH-64', '86-10553', 'N653HM', 'AIRWORTHY', 3792.0, 2523, 2523, DATE '2027-06-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-554', 'UH-60', 'UH-60', '90-10554', 'N654HM', 'AIRWORTHY', 1493.8, 945, 945, DATE '2027-02-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-555', 'CH-47F', 'CH-47F', '87-10555', 'N655HM', 'AIRWORTHY', 3811.7, 2856, 2856, DATE '2027-02-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-556', 'CH-47F', 'CH-47F', '87-10556', 'N656HM', 'AIRWORTHY', 2375.9, 1550, 1550, DATE '2027-01-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-557', 'UH-60', 'UH-60', '90-10557', 'N657HM', 'AIRWORTHY', 3389.8, 2536, 2536, DATE '2026-12-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-558', 'UH-60', 'UH-60', '90-10558', 'N658HM', 'RETIRED', 2786.1, 1798, 1798, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-559', 'CH-47F', 'CH-47F', '87-10559', 'N659HM', 'AIRWORTHY', 3053.9, 2162, 2162, DATE '2027-04-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-560', 'AH-64', 'AH-64', '86-10560', 'N660HM', 'AIRWORTHY', 2886.4, 1779, 1779, DATE '2027-05-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-561', 'Bell 212', 'Bell 212', '70-10561', 'N661HM', 'AIRWORTHY', 152.4, 102, 102, DATE '2027-02-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-562', 'UH-60', 'UH-60', '90-10562', 'N662HM', 'AIRWORTHY', 912.4, 603, 603, DATE '2027-02-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-563', 'UH-60', 'UH-60', '90-10563', 'N663HM', 'IN_MAINTENANCE', 1995.3, 1297, 1297, DATE '2027-02-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-564', 'UH-60', 'UH-60', '90-10564', 'N664HM', 'AIRWORTHY', 509.0, 324, 324, DATE '2027-04-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-565', 'UH-60', 'UH-60', '90-10565', 'N665HM', 'IN_MAINTENANCE', 602.0, 406, 406, DATE '2027-03-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-566', 'UH-60', 'UH-60', '90-10566', 'N666HM', 'IN_MAINTENANCE', 472.7, 342, 342, DATE '2027-06-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-567', 'CH-47F', 'CH-47F', '87-10567', 'N667HM', 'AIRWORTHY', 3532.4, 2479, 2479, DATE '2027-01-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-568', 'CH-47F', 'CH-47F', '87-10568', 'N668HM', 'IN_MAINTENANCE', 2227.3, 1423, 1423, DATE '2026-12-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-569', 'UH-60', 'UH-60', '90-10569', 'N669HM', 'AIRWORTHY', 3850.0, 2442, 2442, DATE '2027-03-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-570', 'UH-60', 'UH-60', '90-10570', 'N670HM', 'AIRWORTHY', 2323.7, 1595, 1595, DATE '2026-12-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-571', 'CH-47F', 'CH-47F', '87-10571', 'N671HM', 'AIRWORTHY', 781.3, 473, 473, DATE '2027-02-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-572', 'UH-60', 'UH-60', '90-10572', 'N672HM', 'AIRWORTHY', 926.2, 689, 689, DATE '2026-12-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-573', 'Bell 212', 'Bell 212', '70-10573', 'N673HM', 'AIRWORTHY', 2948.4, 2012, 2012, DATE '2027-03-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-574', 'CH-47F', 'CH-47F', '87-10574', 'N674HM', 'AIRWORTHY', 1111.4, 697, 697, DATE '2027-01-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-575', 'UH-60', 'UH-60', '90-10575', 'N675HM', 'GROUNDED', 2130.1, 1404, 1404, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-576', 'UH-60', 'UH-60', '90-10576', 'N676HM', 'AIRWORTHY', 2076.7, 1384, 1384, DATE '2027-06-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-577', 'UH-60', 'UH-60', '90-10577', 'N677HM', 'AIRWORTHY', 2383.4, 1609, 1609, DATE '2026-12-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-578', 'UH-60', 'UH-60', '90-10578', 'N678HM', 'AIRWORTHY', 2904.6, 1959, 1959, DATE '2027-06-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-579', 'UH-60', 'UH-60', '90-10579', 'N679HM', 'GROUNDED', 1103.0, 793, 793, DATE '2026-12-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-580', 'CH-47F', 'CH-47F', '87-10580', 'N680HM', 'AIRWORTHY', 1007.3, 682, 682, DATE '2027-05-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-581', 'UH-60', 'UH-60', '90-10581', 'N681HM', 'AIRWORTHY', 3548.3, 2474, 2474, DATE '2027-04-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-582', 'CH-47F', 'CH-47F', '87-10582', 'N682HM', 'RETIRED', 2018.4, 1305, 1305, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-583', 'UH-60', 'UH-60', '90-10583', 'N683HM', 'AIRWORTHY', 132.3, 84, 84, DATE '2027-04-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-584', 'UH-60', 'UH-60', '90-10584', 'N684HM', 'AIRWORTHY', 1169.9, 707, 707, DATE '2027-04-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-585', 'UH-60', 'UH-60', '90-10585', 'N685HM', 'AIRWORTHY', 826.6, 606, 606, DATE '2027-03-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-586', 'UH-60', 'UH-60', '90-10586', 'N686HM', 'AIRWORTHY', 2051.1, 1347, 1347, DATE '2027-06-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-587', 'CH-47F', 'CH-47F', '87-10587', 'N687HM', 'AIRWORTHY', 3417.3, 2304, 2304, DATE '2027-04-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-588', 'AH-64', 'AH-64', '86-10588', 'N688HM', 'AIRWORTHY', 646.6, 420, 420, DATE '2026-12-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-589', 'UH-60', 'UH-60', '90-10589', 'N689HM', 'AIRWORTHY', 2591.9, 1721, 1721, DATE '2027-05-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-590', 'CH-47F', 'CH-47F', '87-10590', 'N690HM', 'RETIRED', 1216.2, 860, 860, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-591', 'UH-60', 'UH-60', '90-10591', 'N691HM', 'AIRWORTHY', 3329.5, 2430, 2430, DATE '2027-06-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-592', 'UH-60', 'UH-60', '90-10592', 'N692HM', 'AIRWORTHY', 2528.2, 1638, 1638, DATE '2027-04-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-593', 'UH-60', 'UH-60', '90-10593', 'N693HM', 'GROUNDED', 1102.3, 710, 710, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-594', 'UH-60', 'UH-60', '90-10594', 'N694HM', 'AIRWORTHY', 3666.6, 2739, 2739, DATE '2027-02-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-595', 'CH-47F', 'CH-47F', '87-10595', 'N695HM', 'AIRWORTHY', 3302.1, 1987, 1987, DATE '2027-04-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-596', 'AH-64', 'AH-64', '86-10596', 'N696HM', 'AIRWORTHY', 2856.2, 1949, 1949, DATE '2027-05-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-597', 'AH-64', 'AH-64', '86-10597', 'N697HM', 'AIRWORTHY', 1030.5, 656, 656, DATE '2027-06-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-598', 'UH-60', 'UH-60', '90-10598', 'N698HM', 'AIRWORTHY', 1685.6, 1104, 1104, DATE '2027-04-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-599', 'UH-60', 'UH-60', '90-10599', 'N699HM', 'AIRWORTHY', 943.5, 617, 617, DATE '2027-04-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-600', 'AH-64', 'AH-64', '86-10600', 'N700HM', 'AIRWORTHY', 3052.8, 2153, 2153, DATE '2027-01-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-601', 'UH-60', 'UH-60', '90-10601', 'N701HM', 'RETIRED', 735.9, 480, 480, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-602', 'UH-60', 'UH-60', '90-10602', 'N702HM', 'AIRWORTHY', 675.1, 471, 471, DATE '2027-03-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-603', 'UH-60', 'UH-60', '90-10603', 'N703HM', 'AIRWORTHY', 933.3, 672, 672, DATE '2027-01-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-604', 'UH-60', 'UH-60', '90-10604', 'N704HM', 'RETIRED', 2392.1, 1720, 1720, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-605', 'AH-64', 'AH-64', '86-10605', 'N705HM', 'RETIRED', 635.9, 453, 453, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-606', 'CH-47F', 'CH-47F', '87-10606', 'N706HM', 'AIRWORTHY', 2588.4, 1927, 1927, DATE '2027-05-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-607', 'UH-60', 'UH-60', '90-10607', 'N707HM', 'AIRWORTHY', 2489.1, 1761, 1761, DATE '2027-04-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-608', 'UH-60', 'UH-60', '90-10608', 'N708HM', 'RETIRED', 1476.9, 1035, 1035, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-609', 'UH-60', 'UH-60', '90-10609', 'N709HM', 'AIRWORTHY', 2423.1, 1698, 1698, DATE '2027-06-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-610', 'UH-60', 'UH-60', '90-10610', 'N710HM', 'AIRWORTHY', 2894.7, 2132, 2132, DATE '2027-03-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-611', 'CH-47F', 'CH-47F', '87-10611', 'N711HM', 'AIRWORTHY', 3399.8, 2221, 2221, DATE '2027-02-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-612', 'CH-47F', 'CH-47F', '87-10612', 'N712HM', 'AIRWORTHY', 3718.2, 2777, 2777, DATE '2027-03-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-613', 'UH-60', 'UH-60', '90-10613', 'N713HM', 'AIRWORTHY', 844.7, 630, 630, DATE '2027-03-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-614', 'UH-60', 'UH-60', '90-10614', 'N714HM', 'AIRWORTHY', 1876.9, 1351, 1351, DATE '2026-12-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-615', 'UH-60', 'UH-60', '90-10615', 'N715HM', 'AIRWORTHY', 2947.2, 2076, 2076, DATE '2027-02-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-616', 'Bell 212', 'Bell 212', '70-10616', 'N716HM', 'AIRWORTHY', 1000.3, 678, 678, DATE '2027-04-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-617', 'UH-60', 'UH-60', '90-10617', 'N717HM', 'IN_MAINTENANCE', 3151.0, 2286, 2286, DATE '2027-03-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-618', 'UH-60', 'UH-60', '90-10618', 'N718HM', 'AIRWORTHY', 2182.1, 1433, 1433, DATE '2027-05-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-619', 'UH-60', 'UH-60', '90-10619', 'N719HM', 'RETIRED', 3371.7, 2181, 2181, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-620', 'UH-60', 'UH-60', '90-10620', 'N720HM', 'AIRWORTHY', 3607.7, 2547, 2547, DATE '2027-03-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-621', 'AH-64', 'AH-64', '86-10621', 'N721HM', 'AIRWORTHY', 2357.1, 1751, 1751, DATE '2027-01-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-622', 'UH-60', 'UH-60', '90-10622', 'N722HM', 'AIRWORTHY', 1591.5, 1191, 1191, DATE '2027-06-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-623', 'Bell 212', 'Bell 212', '70-10623', 'N723HM', 'AIRWORTHY', 2919.2, 2135, 2135, DATE '2027-06-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-624', 'UH-60', 'UH-60', '90-10624', 'N724HM', 'AIRWORTHY', 2554.6, 1902, 1902, DATE '2027-03-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-625', 'UH-60', 'UH-60', '90-10625', 'N725HM', 'AIRWORTHY', 2001.4, 1229, 1229, DATE '2027-03-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-626', 'CH-47F', 'CH-47F', '87-10626', 'N726HM', 'GROUNDED', 2976.9, 2219, 2219, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-627', 'UH-60', 'UH-60', '90-10627', 'N727HM', 'AIRWORTHY', 997.3, 631, 631, DATE '2026-12-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-628', 'UH-60', 'UH-60', '90-10628', 'N728HM', 'IN_MAINTENANCE', 2071.4, 1542, 1542, DATE '2027-05-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-629', 'UH-60', 'UH-60', '90-10629', 'N729HM', 'RETIRED', 3850.2, 2358, 2358, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-630', 'AH-64', 'AH-64', '86-10630', 'N730HM', 'GROUNDED', 2346.0, 1614, 1614, DATE '2027-02-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-631', 'UH-60', 'UH-60', '90-10631', 'N731HM', 'AIRWORTHY', 2857.8, 1963, 1963, DATE '2027-04-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-632', 'UH-60', 'UH-60', '90-10632', 'N732HM', 'AIRWORTHY', 3024.1, 2217, 2217, DATE '2026-12-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-633', 'AH-64', 'AH-64', '86-10633', 'N733HM', 'AIRWORTHY', 1604.2, 972, 972, DATE '2026-12-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-634', 'UH-60', 'UH-60', '90-10634', 'N734HM', 'AIRWORTHY', 768.4, 541, 541, DATE '2026-12-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-635', 'UH-60', 'UH-60', '90-10635', 'N735HM', 'AIRWORTHY', 3505.5, 2235, 2235, DATE '2027-01-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-636', 'CH-47F', 'CH-47F', '87-10636', 'N736HM', 'AIRWORTHY', 2532.6, 1707, 1707, DATE '2027-05-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-637', 'UH-60', 'UH-60', '90-10637', 'N737HM', 'AIRWORTHY', 422.9, 280, 280, DATE '2027-03-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-638', 'CH-47F', 'CH-47F', '87-10638', 'N738HM', 'AIRWORTHY', 2951.0, 1793, 1793, DATE '2027-06-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-639', 'CH-47F', 'CH-47F', '87-10639', 'N739HM', 'AIRWORTHY', 2182.8, 1446, 1446, DATE '2027-02-20');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-640', 'UH-60', 'UH-60', '90-10640', 'N740HM', 'IN_MAINTENANCE', 1773.5, 1167, 1167, DATE '2027-06-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-641', 'CH-47F', 'CH-47F', '87-10641', 'N741HM', 'AIRWORTHY', 912.9, 576, 576, DATE '2026-12-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-642', 'CH-47F', 'CH-47F', '87-10642', 'N742HM', 'AIRWORTHY', 3530.8, 2420, 2420, DATE '2027-04-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-643', 'UH-60', 'UH-60', '90-10643', 'N743HM', 'AIRWORTHY', 3294.7, 2372, 2372, DATE '2027-04-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-644', 'CH-47F', 'CH-47F', '87-10644', 'N744HM', 'IN_MAINTENANCE', 754.3, 462, 462, DATE '2027-02-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-645', 'UH-60', 'UH-60', '90-10645', 'N745HM', 'IN_MAINTENANCE', 929.1, 651, 651, DATE '2027-05-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-646', 'Bell 212', 'Bell 212', '70-10646', 'N746HM', 'AIRWORTHY', 3535.4, 2202, 2202, DATE '2027-02-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-647', 'AH-64', 'AH-64', '86-10647', 'N747HM', 'AIRWORTHY', 2279.0, 1400, 1400, DATE '2027-01-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-648', 'UH-60', 'UH-60', '90-10648', 'N748HM', 'AIRWORTHY', 724.2, 528, 528, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-649', 'Bell 212', 'Bell 212', '70-10649', 'N749HM', 'AIRWORTHY', 1341.3, 904, 904, DATE '2027-04-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-650', 'AH-64', 'AH-64', '86-10650', 'N750HM', 'AIRWORTHY', 666.0, 412, 412, DATE '2027-01-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-651', 'UH-60', 'UH-60', '90-10651', 'N751HM', 'IN_MAINTENANCE', 2684.2, 2002, 2002, DATE '2026-12-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-652', 'UH-60', 'UH-60', '90-10652', 'N752HM', 'AIRWORTHY', 882.3, 597, 597, DATE '2027-01-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-653', 'UH-60', 'UH-60', '90-10653', 'N753HM', 'AIRWORTHY', 3623.4, 2457, 2457, DATE '2027-02-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-654', 'CH-47F', 'CH-47F', '87-10654', 'N754HM', 'RETIRED', 3412.5, 2243, 2243, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-655', 'UH-60', 'UH-60', '90-10655', 'N755HM', 'AIRWORTHY', 1554.6, 972, 972, DATE '2026-12-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-656', 'UH-60', 'UH-60', '90-10656', 'N756HM', 'AIRWORTHY', 268.1, 195, 195, DATE '2027-06-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-657', 'Bell 212', 'Bell 212', '70-10657', 'N757HM', 'AIRWORTHY', 1473.9, 1009, 1009, DATE '2027-02-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-658', 'UH-60', 'UH-60', '90-10658', 'N758HM', 'AIRWORTHY', 1233.0, 817, 817, DATE '2027-03-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-659', 'UH-60', 'UH-60', '90-10659', 'N759HM', 'AIRWORTHY', 2661.4, 1621, 1621, DATE '2027-05-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-660', 'UH-60', 'UH-60', '90-10660', 'N760HM', 'AIRWORTHY', 3092.3, 2165, 2165, DATE '2027-01-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-661', 'UH-60', 'UH-60', '90-10661', 'N761HM', 'AIRWORTHY', 2472.9, 1589, 1589, DATE '2027-02-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-662', 'UH-60', 'UH-60', '90-10662', 'N762HM', 'AIRWORTHY', 3808.6, 2519, 2519, DATE '2027-01-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-663', 'UH-60', 'UH-60', '90-10663', 'N763HM', 'AIRWORTHY', 3951.1, 2478, 2478, DATE '2027-02-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-664', 'CH-47F', 'CH-47F', '87-10664', 'N764HM', 'GROUNDED', 1749.4, 1236, 1236, DATE '2026-12-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-665', 'UH-60', 'UH-60', '90-10665', 'N765HM', 'AIRWORTHY', 2905.7, 1876, 1876, DATE '2026-12-28');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-666', 'UH-60', 'UH-60', '90-10666', 'N766HM', 'AIRWORTHY', 124.9, 79, 79, DATE '2027-05-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-667', 'Bell 212', 'Bell 212', '70-10667', 'N767HM', 'AIRWORTHY', 224.5, 143, 143, DATE '2026-12-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-668', 'UH-60', 'UH-60', '90-10668', 'N768HM', 'AIRWORTHY', 1359.7, 979, 979, DATE '2027-04-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-669', 'CH-47F', 'CH-47F', '87-10669', 'N769HM', 'IN_MAINTENANCE', 3187.3, 1940, 1940, DATE '2027-01-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-670', 'UH-60', 'UH-60', '90-10670', 'N770HM', 'AIRWORTHY', 2912.0, 1923, 1923, DATE '2026-12-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-671', 'UH-60', 'UH-60', '90-10671', 'N771HM', 'AIRWORTHY', 3925.3, 2664, 2664, DATE '2027-02-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-672', 'CH-47F', 'CH-47F', '87-10672', 'N772HM', 'AIRWORTHY', 1572.2, 1013, 1013, DATE '2026-12-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-673', 'CH-47F', 'CH-47F', '87-10673', 'N773HM', 'GROUNDED', 2990.8, 1955, 1955, DATE '2027-05-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-674', 'UH-60', 'UH-60', '90-10674', 'N774HM', 'AIRWORTHY', 1282.5, 850, 850, DATE '2027-04-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-675', 'UH-60', 'UH-60', '90-10675', 'N775HM', 'AIRWORTHY', 2524.7, 1726, 1726, DATE '2027-02-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-676', 'UH-60', 'UH-60', '90-10676', 'N776HM', 'AIRWORTHY', 766.1, 504, 504, DATE '2027-02-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-677', 'Bell 212', 'Bell 212', '70-10677', 'N777HM', 'AIRWORTHY', 756.7, 534, 534, DATE '2027-04-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-678', 'AH-64', 'AH-64', '86-10678', 'N778HM', 'IN_MAINTENANCE', 2520.6, 1582, 1582, DATE '2026-12-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-679', 'CH-47F', 'CH-47F', '87-10679', 'N779HM', 'RETIRED', 3773.3, 2614, 2614, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-680', 'UH-60', 'UH-60', '90-10680', 'N780HM', 'AIRWORTHY', 3340.7, 2426, 2426, DATE '2027-01-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-681', 'UH-60', 'UH-60', '90-10681', 'N781HM', 'AIRWORTHY', 2513.4, 1668, 1668, DATE '2027-01-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-682', 'CH-47F', 'CH-47F', '87-10682', 'N782HM', 'IN_MAINTENANCE', 196.1, 138, 138, DATE '2027-04-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-683', 'UH-60', 'UH-60', '90-10683', 'N783HM', 'AIRWORTHY', 1619.6, 1093, 1093, DATE '2027-04-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-684', 'AH-64', 'AH-64', '86-10684', 'N784HM', 'AIRWORTHY', 739.5, 454, 454, DATE '2027-05-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-685', 'UH-60', 'UH-60', '90-10685', 'N785HM', 'RETIRED', 1079.0, 698, 698, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-686', 'AH-64', 'AH-64', '86-10686', 'N786HM', 'AIRWORTHY', 2757.2, 2011, 2011, DATE '2027-04-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-687', 'UH-60', 'UH-60', '90-10687', 'N787HM', 'AIRWORTHY', 2542.1, 1897, 1897, DATE '2027-02-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-688', 'UH-60', 'UH-60', '90-10688', 'N788HM', 'AIRWORTHY', 760.5, 480, 480, DATE '2027-02-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-689', 'UH-60', 'UH-60', '90-10689', 'N789HM', 'GROUNDED', 2724.5, 1802, 1802, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-690', 'UH-60', 'UH-60', '90-10690', 'N790HM', 'AIRWORTHY', 3774.2, 2470, 2470, DATE '2027-06-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-691', 'UH-60', 'UH-60', '90-10691', 'N791HM', 'RETIRED', 567.9, 369, 369, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-692', 'UH-60', 'UH-60', '90-10692', 'N792HM', 'AIRWORTHY', 3164.8, 2038, 2038, DATE '2027-01-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-693', 'UH-60', 'UH-60', '90-10693', 'N793HM', 'IN_MAINTENANCE', 2807.1, 1821, 1821, DATE '2027-05-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-694', 'UH-60', 'UH-60', '90-10694', 'N794HM', 'RETIRED', 1338.0, 910, 910, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-695', 'UH-60', 'UH-60', '90-10695', 'N795HM', 'AIRWORTHY', 3484.2, 2549, 2549, DATE '2027-04-15');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-696', 'UH-60', 'UH-60', '90-10696', 'N796HM', 'RETIRED', 3606.7, 2404, 2404, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-697', 'CH-47F', 'CH-47F', '87-10697', 'N797HM', 'AIRWORTHY', 1752.5, 1174, 1174, DATE '2027-01-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-698', 'AH-64', 'AH-64', '86-10698', 'N798HM', 'AIRWORTHY', 2419.8, 1764, 1764, DATE '2027-04-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-699', 'UH-60', 'UH-60', '90-10699', 'N799HM', 'AIRWORTHY', 1689.1, 1074, 1074, DATE '2027-02-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-700', 'CH-47F', 'CH-47F', '87-10700', 'N800HM', 'AIRWORTHY', 3648.6, 2685, 2685, DATE '2027-03-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-701', 'UH-60', 'UH-60', '90-10701', 'N801HM', 'AIRWORTHY', 118.4, 86, 86, DATE '2027-04-10');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-702', 'UH-60', 'UH-60', '90-10702', 'N802HM', 'RETIRED', 1014.4, 618, 618, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-703', 'AH-64', 'AH-64', '86-10703', 'N803HM', 'AIRWORTHY', 1544.8, 1078, 1078, DATE '2027-04-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-704', 'UH-60', 'UH-60', '90-10704', 'N804HM', 'AIRWORTHY', 1692.3, 1139, 1139, DATE '2027-05-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-705', 'UH-60', 'UH-60', '90-10705', 'N805HM', 'AIRWORTHY', 3273.8, 1985, 1985, DATE '2027-06-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-706', 'AH-64', 'AH-64', '86-10706', 'N806HM', 'AIRWORTHY', 1575.0, 1006, 1006, DATE '2027-05-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-707', 'UH-60', 'UH-60', '90-10707', 'N807HM', 'AIRWORTHY', 3647.2, 2486, 2486, DATE '2026-12-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-708', 'Bell 212', 'Bell 212', '70-10708', 'N808HM', 'AIRWORTHY', 2723.0, 1973, 1973, DATE '2027-04-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-709', 'AH-64', 'AH-64', '86-10709', 'N809HM', 'AIRWORTHY', 2530.8, 1865, 1865, DATE '2027-03-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-710', 'UH-60', 'UH-60', '90-10710', 'N810HM', 'AIRWORTHY', 1335.0, 881, 881, DATE '2027-01-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-711', 'UH-60', 'UH-60', '90-10711', 'N811HM', 'GROUNDED', 1092.1, 766, 766, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-712', 'CH-47F', 'CH-47F', '87-10712', 'N812HM', 'AIRWORTHY', 1943.1, 1366, 1366, DATE '2026-12-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-713', 'CH-47F', 'CH-47F', '87-10713', 'N813HM', 'AIRWORTHY', 3043.9, 2082, 2082, DATE '2027-05-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-714', 'UH-60', 'UH-60', '90-10714', 'N814HM', 'AIRWORTHY', 475.8, 342, 342, DATE '2027-04-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-715', 'Bell 212', 'Bell 212', '70-10715', 'N815HM', 'IN_MAINTENANCE', 3266.9, 2089, 2089, DATE '2027-06-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-716', 'Bell 212', 'Bell 212', '70-10716', 'N816HM', 'AIRWORTHY', 2167.2, 1349, 1349, DATE '2027-06-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-717', 'AH-64', 'AH-64', '86-10717', 'N817HM', 'AIRWORTHY', 2820.3, 2069, 2069, DATE '2027-02-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-718', 'UH-60', 'UH-60', '90-10718', 'N818HM', 'AIRWORTHY', 2114.3, 1389, 1389, DATE '2027-06-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-719', 'Bell 212', 'Bell 212', '70-10719', 'N819HM', 'AIRWORTHY', 2696.0, 1752, 1752, DATE '2027-04-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-720', 'Bell 212', 'Bell 212', '70-10720', 'N820HM', 'AIRWORTHY', 187.9, 123, 123, DATE '2027-01-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-721', 'UH-60', 'UH-60', '90-10721', 'N821HM', 'AIRWORTHY', 2421.2, 1684, 1684, DATE '2027-02-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-722', 'UH-60', 'UH-60', '90-10722', 'N822HM', 'AIRWORTHY', 3484.2, 2324, 2324, DATE '2027-01-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-723', 'UH-60', 'UH-60', '90-10723', 'N823HM', 'IN_MAINTENANCE', 3387.0, 2348, 2348, DATE '2026-12-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-724', 'CH-47F', 'CH-47F', '87-10724', 'N824HM', 'AIRWORTHY', 2643.1, 1810, 1810, DATE '2027-04-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-725', 'CH-47F', 'CH-47F', '87-10725', 'N825HM', 'IN_MAINTENANCE', 3407.5, 2381, 2381, DATE '2026-12-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-726', 'UH-60', 'UH-60', '90-10726', 'N826HM', 'AIRWORTHY', 2845.1, 1934, 1934, DATE '2027-02-03');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-727', 'UH-60', 'UH-60', '90-10727', 'N827HM', 'AIRWORTHY', 3153.3, 2065, 2065, DATE '2026-12-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-728', 'UH-60', 'UH-60', '90-10728', 'N828HM', 'GROUNDED', 2538.5, 1779, 1779, DATE '2026-12-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-729', 'UH-60', 'UH-60', '90-10729', 'N829HM', 'AIRWORTHY', 3451.7, 2518, 2518, DATE '2027-01-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-730', 'UH-60', 'UH-60', '90-10730', 'N830HM', 'AIRWORTHY', 1453.6, 1037, 1037, DATE '2026-12-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-731', 'UH-60', 'UH-60', '90-10731', 'N831HM', 'AIRWORTHY', 1030.5, 753, 753, DATE '2027-04-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-732', 'UH-60', 'UH-60', '90-10732', 'N832HM', 'IN_MAINTENANCE', 2919.2, 2027, 2027, DATE '2027-04-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-733', 'CH-47F', 'CH-47F', '87-10733', 'N833HM', 'GROUNDED', 3298.3, 2141, 2141, DATE '2027-05-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-734', 'UH-60', 'UH-60', '90-10734', 'N834HM', 'RETIRED', 2870.4, 2093, 2093, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-735', 'CH-47F', 'CH-47F', '87-10735', 'N835HM', 'AIRWORTHY', 629.2, 458, 458, DATE '2027-06-07');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-736', 'UH-60', 'UH-60', '90-10736', 'N836HM', 'AIRWORTHY', 2498.3, 1831, 1831, DATE '2027-06-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-737', 'UH-60', 'UH-60', '90-10737', 'N837HM', 'AIRWORTHY', 829.9, 516, 516, DATE '2027-03-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-738', 'UH-60', 'UH-60', '90-10738', 'N838HM', 'IN_MAINTENANCE', 3705.2, 2290, 2290, DATE '2027-06-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-739', 'Bell 212', 'Bell 212', '70-10739', 'N839HM', 'IN_MAINTENANCE', 2031.7, 1437, 1437, DATE '2027-03-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-740', 'UH-60', 'UH-60', '90-10740', 'N840HM', 'AIRWORTHY', 2076.1, 1271, 1271, DATE '2027-01-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-741', 'UH-60', 'UH-60', '90-10741', 'N841HM', 'AIRWORTHY', 2939.5, 2110, 2110, DATE '2026-12-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-742', 'CH-47F', 'CH-47F', '87-10742', 'N842HM', 'AIRWORTHY', 244.4, 181, 181, DATE '2027-02-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-743', 'CH-47F', 'CH-47F', '87-10743', 'N843HM', 'AIRWORTHY', 200.6, 131, 131, DATE '2026-12-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-744', 'AH-64', 'AH-64', '86-10744', 'N844HM', 'IN_MAINTENANCE', 3157.1, 2207, 2207, DATE '2027-06-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-745', 'Bell 212', 'Bell 212', '70-10745', 'N845HM', 'RETIRED', 1846.8, 1239, 1239, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-746', 'UH-60', 'UH-60', '90-10746', 'N846HM', 'AIRWORTHY', 393.2, 251, 251, DATE '2027-05-12');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-747', 'AH-64', 'AH-64', '86-10747', 'N847HM', 'AIRWORTHY', 1505.5, 1093, 1093, DATE '2027-01-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-748', 'UH-60', 'UH-60', '90-10748', 'N848HM', 'AIRWORTHY', 1347.1, 879, 879, DATE '2027-05-01');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-749', 'Bell 212', 'Bell 212', '70-10749', 'N849HM', 'AIRWORTHY', 3660.5, 2408, 2408, DATE '2027-03-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-750', 'Bell 212', 'Bell 212', '70-10750', 'N850HM', 'RETIRED', 3787.4, 2761, 2761, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-751', 'UH-60', 'UH-60', '90-10751', 'N851HM', 'AIRWORTHY', 499.7, 339, 339, DATE '2027-03-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-752', 'UH-60', 'UH-60', '90-10752', 'N852HM', 'AIRWORTHY', 2920.7, 1810, 1810, DATE '2026-12-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-753', 'Bell 212', 'Bell 212', '70-10753', 'N853HM', 'AIRWORTHY', 3383.5, 2443, 2443, DATE '2027-04-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-754', 'UH-60', 'UH-60', '90-10754', 'N854HM', 'AIRWORTHY', 3486.9, 2612, 2612, DATE '2026-12-27');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-755', 'UH-60', 'UH-60', '90-10755', 'N855HM', 'GROUNDED', 283.0, 184, 184, DATE '2027-01-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-756', 'AH-64', 'AH-64', '86-10756', 'N856HM', 'RETIRED', 1976.1, 1189, 1189, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-757', 'UH-60', 'UH-60', '90-10757', 'N857HM', 'AIRWORTHY', 2896.0, 1851, 1851, DATE '2027-02-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-758', 'CH-47F', 'CH-47F', '87-10758', 'N858HM', 'AIRWORTHY', 364.9, 235, 235, DATE '2027-01-09');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-759', 'UH-60', 'UH-60', '90-10759', 'N859HM', 'AIRWORTHY', 2076.6, 1310, 1310, DATE '2027-06-30');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-760', 'Bell 212', 'Bell 212', '70-10760', 'N860HM', 'IN_MAINTENANCE', 2259.8, 1369, 1369, DATE '2026-12-19');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-761', 'CH-47F', 'CH-47F', '87-10761', 'N861HM', 'AIRWORTHY', 3868.2, 2798, 2798, DATE '2027-04-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-762', 'UH-60', 'UH-60', '90-10762', 'N862HM', 'AIRWORTHY', 3397.0, 2355, 2355, DATE '2027-01-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-763', 'AH-64', 'AH-64', '86-10763', 'N863HM', 'AIRWORTHY', 3974.7, 2972, 2972, DATE '2027-06-11');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-764', 'CH-47F', 'CH-47F', '87-10764', 'N864HM', 'AIRWORTHY', 1872.4, 1382, 1382, DATE '2026-12-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-765', 'UH-60', 'UH-60', '90-10765', 'N865HM', 'AIRWORTHY', 1177.9, 768, 768, DATE '2027-05-21');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-766', 'UH-60', 'UH-60', '90-10766', 'N866HM', 'RETIRED', 967.8, 659, 659, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-767', 'UH-60', 'UH-60', '90-10767', 'N867HM', 'AIRWORTHY', 3900.6, 2919, 2919, DATE '2027-05-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-768', 'UH-60', 'UH-60', '90-10768', 'N868HM', 'AIRWORTHY', 2997.6, 1808, 1808, DATE '2027-04-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-769', 'CH-47F', 'CH-47F', '87-10769', 'N869HM', 'AIRWORTHY', 3702.3, 2355, 2355, DATE '2027-03-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-770', 'UH-60', 'UH-60', '90-10770', 'N870HM', 'AIRWORTHY', 3911.1, 2829, 2829, DATE '2027-06-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-771', 'UH-60', 'UH-60', '90-10771', 'N871HM', 'AIRWORTHY', 777.4, 542, 542, DATE '2027-02-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-772', 'UH-60', 'UH-60', '90-10772', 'N872HM', 'IN_MAINTENANCE', 3780.6, 2788, 2788, DATE '2027-05-24');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-773', 'UH-60', 'UH-60', '90-10773', 'N873HM', 'AIRWORTHY', 2995.8, 2191, 2191, DATE '2027-02-18');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-774', 'UH-60', 'UH-60', '90-10774', 'N874HM', 'AIRWORTHY', 1229.6, 844, 844, DATE '2026-12-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-775', 'UH-60', 'UH-60', '90-10775', 'N875HM', 'AIRWORTHY', 2607.3, 1930, 1930, DATE '2027-03-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-776', 'UH-60', 'UH-60', '90-10776', 'N876HM', 'AIRWORTHY', 2203.9, 1353, 1353, DATE '2027-02-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-777', 'UH-60', 'UH-60', '90-10777', 'N877HM', 'AIRWORTHY', 3643.1, 2478, 2478, DATE '2027-01-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-778', 'CH-47F', 'CH-47F', '87-10778', 'N878HM', 'AIRWORTHY', 137.0, 86, 86, DATE '2027-03-06');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-779', 'UH-60', 'UH-60', '90-10779', 'N879HM', 'AIRWORTHY', 3654.2, 2333, 2333, DATE '2027-03-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-780', 'AH-64', 'AH-64', '86-10780', 'N880HM', 'AIRWORTHY', 985.3, 682, 682, DATE '2027-04-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-781', 'CH-47F', 'CH-47F', '87-10781', 'N881HM', 'AIRWORTHY', 2917.1, 1790, 1790, DATE '2026-12-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-782', 'UH-60', 'UH-60', '90-10782', 'N882HM', 'AIRWORTHY', 1620.6, 988, 988, DATE '2027-02-16');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-783', 'CH-47F', 'CH-47F', '87-10783', 'N883HM', 'AIRWORTHY', 3235.6, 2218, 2218, DATE '2027-03-31');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-784', 'UH-60', 'UH-60', '90-10784', 'N884HM', 'AIRWORTHY', 1803.1, 1200, 1200, DATE '2026-12-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-785', 'UH-60', 'UH-60', '90-10785', 'N885HM', 'IN_MAINTENANCE', 931.8, 587, 587, DATE '2027-06-25');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-786', 'UH-60', 'UH-60', '90-10786', 'N886HM', 'AIRWORTHY', 483.2, 352, 352, DATE '2027-01-05');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-787', 'Bell 212', 'Bell 212', '70-10787', 'N887HM', 'AIRWORTHY', 3217.3, 2375, 2375, DATE '2027-01-14');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-788', 'UH-60', 'UH-60', '90-10788', 'N888HM', 'AIRWORTHY', 3712.4, 2696, 2696, DATE '2027-03-23');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-789', 'CH-47F', 'CH-47F', '87-10789', 'N889HM', 'AIRWORTHY', 2976.5, 1838, 1838, DATE '2027-04-17');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-790', 'CH-47F', 'CH-47F', '87-10790', 'N890HM', 'AIRWORTHY', 2930.1, 2044, 2044, DATE '2027-03-26');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-791', 'AH-64', 'AH-64', '86-10791', 'N891HM', 'AIRWORTHY', 3124.1, 2229, 2229, DATE '2027-06-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-792', 'CH-47F', 'CH-47F', '87-10792', 'N892HM', 'AIRWORTHY', 595.9, 415, 415, DATE '2027-06-08');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-793', 'UH-60', 'UH-60', '90-10793', 'N893HM', 'AIRWORTHY', 2072.7, 1371, 1371, DATE '2027-05-29');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-794', 'UH-60', 'UH-60', '90-10794', 'N894HM', 'RETIRED', 596.8, 439, 439, NULL);

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-795', 'UH-60', 'UH-60', '90-10795', 'N895HM', 'IN_MAINTENANCE', 3635.0, 2543, 2543, DATE '2027-05-22');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-796', 'CH-47F', 'CH-47F', '87-10796', 'N896HM', 'AIRWORTHY', 1169.3, 823, 823, DATE '2027-05-04');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-797', 'UH-60', 'UH-60', '90-10797', 'N897HM', 'AIRWORTHY', 1818.5, 1194, 1194, DATE '2027-05-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-798', 'CH-47F', 'CH-47F', '87-10798', 'N898HM', 'AIRWORTHY', 2098.4, 1559, 1559, DATE '2026-12-13');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-799', 'UH-60', 'UH-60', '90-10799', 'N899HM', 'AIRWORTHY', 2736.2, 1704, 1704, DATE '2027-01-02');

INSERT INTO assets (code, name, type, serial_number, registration, status, total_hours, total_cycles, total_landings, next_maintenance_due)
VALUES ('HELI-800', 'AH-64', 'AH-64', '86-10800', 'N900HM', 'GROUNDED', 388.5, 254, 254, DATE '2027-04-16');
