# BE-01 · Requirement ownership

[Back to audit](README.md). Proposed primary delivery phases for traceability. Rows overlap across catalogs. They do not count as independent implementation units. Frontend-only items need regression verification in the assigned phase. Ownership does not certify existing backend support.

| ID | Feature | Dependency | Phase |
|---|---|---|---|
| A001 | One vehicle and driver register | Shared service | BE-07 |
| A002 | Shared transactions across devices | Shared service | BE-11 |
| A003 | Named accounts for field staff | Shared service | BE-03 |
| A004 | Project and company permissions | Shared service | BE-04 |
| A005 | Independent approval | Shared service | BE-04 |
| A006 | Change history and reversals | Shared service | BE-04 |
| A007 | API coverage and integration tests | Shared service | BE-17 |
| A008 | Separate demo and live data | Shared service | BE-11 |
| A009 | Compatible, replaceable QR labels | Shared service | BE-08 |
| A010 | Concurrent scan protection | Shared service | BE-08 |
| A011 | Offline queue and conflict review | Shared service | BE-15 |
| A012 | Meter photos and exceptions | Shared service | BE-15 |
| A013 | Meter replacement history | Shared service | BE-08 |
| A014 | Dual KM and engine-hour readings | Shared service | BE-08 |
| A015 | Working, waiting and idle time | Shared service | BE-08 |
| A016 | Driver mode in three languages | Frontend | BE-08 |
| A017 | Missing and open run checklist | Shared service | BE-08 |
| A018 | Supervisor assignment and cover | Shared service | BE-04 |
| A019 | Approval deadlines and reminders | Shared service | BE-15 |
| A020 | Exception-first review | Frontend | BE-08 |
| A021 | Overnight and month-cutoff policy | Shared service | BE-14 |
| A022 | Period lock and controlled reopening | Shared service | BE-14 |
| A023 | Signed daily and monthly sheets | Frontend | BE-08 |
| A024 | Daily totals reconciliation | Shared service | BE-08 |
| A025 | Vehicle requests and approval | Shared service | BE-08 |
| A026 | Booking calendar | Shared service | BE-08 |
| A027 | Shift roster and driver eligibility | Shared service | BE-06 |
| A028 | Dispatch and arrival handover | Shared service | BE-08 |
| A029 | Load tickets and site quantities | Shared service | BE-08 |
| A030 | Weighbridge connection | Device feed | BE-15 |
| A031 | Cost per unit of work | Frontend | BE-16 |
| A032 | Idle-fleet reallocation | Shared service | BE-16 |
| A033 | Dated hire agreements | Shared service | BE-14 |
| A034 | Minimums and special rates | Shared service | BE-14 |
| A035 | Fuel linked to contract and run | Shared service | BE-14 |
| A036 | Statement approval and disputes | Shared service | BE-14 |
| A037 | Payment register and rolling balance | Shared service | BE-14 |
| A038 | Invoice matching | Shared service | BE-14 |
| A039 | Owner self-service | Shared service | BE-14 |
| A040 | Hire versus own comparison | Frontend | BE-14 |
| A041 | Multiple tanks and fuel grades | Shared service | BE-12 |
| A042 | Tank dip and day-end variance | Shared service | BE-12 |
| A043 | Tanker receipt verification | Shared service | BE-12 |
| A044 | Tank-to-tank transfers | Shared service | BE-12 |
| A045 | Pump readings and calibration | Shared service | BE-12 |
| A046 | Station vouchers and receipts | Shared service | BE-12 |
| A047 | Fuel valuation and corrections | Shared service | BE-12 |
| A048 | Refill forecast | Frontend | BE-12 |
| A049 | KM/L and L/HR baselines | Frontend | BE-12 |
| A050 | Full-to-full consumption | Shared service | BE-12 |
| A051 | Unusual fuel issue review | Shared service | BE-12 |
| A052 | Live map and last signal | Device feed | BE-15 |
| A053 | Geofences and route playback | Device feed | BE-15 |
| A054 | Engine and odometer feed | Device feed | BE-15 |
| A055 | Fuel level sensors | Device feed | BE-15 |
| A056 | Driver event review | Device feed | BE-15 |
| A057 | Units and pack conversion | Shared service | BE-13 |
| A058 | Bins, serials and batches | Shared service | BE-13 |
| A059 | Parts compatibility | Shared service | BE-13 |
| A060 | Reserve parts against a job | Shared service | BE-13 |
| A061 | Returns and damaged items | Shared service | BE-13 |
| A062 | Stock counts and adjustments | Shared service | BE-13 |
| A063 | Transfer in transit | Shared service | BE-13 |
| A064 | Reorder and slow stock | Frontend | BE-13 |
| A065 | Purchase requests | Shared service | BE-13 |
| A066 | Quotations and comparisons | Shared service | BE-13 |
| A067 | Spending limits | Shared service | BE-13 |
| A068 | Purchase orders | Shared service | BE-13 |
| A069 | Goods received notes | Shared service | BE-13 |
| A070 | Three-way invoice check | Shared service | BE-13 |
| A071 | Supplier returns and credits | Shared service | BE-13 |
| A072 | Supplier scorecard | Frontend | BE-13 |
| A073 | Automatic service due dates | Shared service | BE-09 |
| A074 | Inspection to work order | Shared service | BE-09 |
| A075 | Workshop capacity calendar | Shared service | BE-09 |
| A076 | Job card costing | Shared service | BE-09 |
| A077 | Estimate and overrun approval | Shared service | BE-09 |
| A078 | Outside garage workflow | Shared service | BE-09 |
| A079 | Release after inspection | Shared service | BE-09 |
| A080 | Reliability and downtime | Frontend | BE-09 |
| A081 | Tyre position history | Shared service | BE-09 |
| A082 | Tyre wear and retreading | Shared service | BE-09 |
| A083 | Battery lifecycle | Shared service | BE-09 |
| A084 | Major component history | Shared service | BE-09 |
| A085 | Warranty recovery | Shared service | BE-09 |
| A086 | Roadside recovery | Shared service | BE-09 |
| A087 | Repeat repair analysis | Frontend | BE-09 |
| A088 | Condition monitoring | Shared service | BE-15 |
| A089 | Pre-start and end-of-shift checks | Shared service | BE-08 |
| A090 | Document validity at dispatch | Shared service | BE-07 |
| A091 | Renewal calendar | Shared service | BE-07 |
| A092 | Incident and near-miss file | Shared service | BE-07 |
| A093 | Insurance claim tracking | Shared service | BE-07 |
| A094 | Driver hours and rest | Shared service | BE-06 |
| A095 | Toolbox talks and certification | Shared service | BE-06 |
| A096 | Corrective action follow-up | Shared service | BE-09 |
| A097 | Acquisition register | Shared service | BE-07 |
| A098 | Depreciation and lease schedules | Shared service | BE-14 |
| A099 | Separate profitability measures | Frontend | BE-14 |
| A100 | Total ownership cost | Shared service | BE-14 |
| A101 | Shared cost allocation | Shared service | BE-14 |
| A102 | Replacement scenarios | Frontend | BE-14 |
| A103 | Disposal and resale | Shared service | BE-14 |
| A104 | Payback and utilisation scenarios | Frontend | BE-14 |
| A105 | Budget versus committed and actual | Shared service | BE-14 |
| A106 | Internal charge versus external sale | Shared service | BE-14 |
| A107 | Rates by task and customer | Shared service | BE-14 |
| A108 | Client certification of work | Shared service | BE-14 |
| A109 | Invoice and credit notes | Shared service | BE-14 |
| A110 | Site expenses and driver advances | Shared service | BE-14 |
| A111 | Receipts and outstanding invoices | Shared service | BE-14 |
| A112 | Accounting and payroll export | Shared service | BE-14 |
| A113 | Finish the four empty reports | Frontend | BE-10 |
| A114 | Separate project and location reports | Frontend | BE-10 |
| A115 | Action queues by role | Frontend | BE-04 |
| A116 | Traceable dashboard totals | Frontend | BE-16 |
| A117 | Availability and utilisation | Frontend | BE-16 |
| A118 | Scheduled reports and alerts | Shared service | BE-15 |
| A119 | Validated anomaly detection | Shared service | BE-16 |
| A120 | Breakdown forecasting | Shared service | BE-16 |
| A121 | Spreadsheet import preview | Frontend | BE-17 |
| A122 | Validated demo restore | Frontend | BE-17 |
| A123 | Backup and recovery rehearsal | Shared service | BE-17 |
| A124 | Document and location privacy | Shared service | BE-04 |
| A125 | Accessible, low-data mobile screens | Frontend | BE-17 |
| A126 | Pilot and regression scenarios | Shared service | BE-17 |
| A127 | Failed transaction monitoring | Shared service | BE-18 |
| A128 | Sensor and connection health | Shared service | BE-15 |

## ERP controls · P0

| ID | Control | Group | Phase |
|---|---|---|---|
| M01.01 | Tenant provisioning | Platform | BE-11 |
| M01.02 | Module entitlements | Platform | BE-11 |
| M01.03 | Support access | Platform | BE-11 |
| M01.04 | Suspension and exit | Platform | BE-11 |
| M01.05 | Configuration releases and rollback | Platform | BE-11 |
| M02.01 | Federation and sign-in | Identity | BE-03 |
| M02.02 | Memberships | Identity | BE-03 |
| M02.03 | Roles and grants | Identity | BE-03 |
| M02.04 | Role assignments | Identity | BE-03 |
| M02.05 | Devices and sessions | Identity | BE-03 |
| M02.06 | Service accounts | Identity | BE-03 |
| M02.07 | Access recertification | Identity | BE-03 |
| M04.01 | Approval policies | Workflow | BE-04 |
| M04.02 | Approval inbox | Workflow | BE-04 |
| M04.03 | Delegation | Workflow | BE-04 |
| M04.04 | Escalations and reminders | Workflow | BE-04 |
| M04.05 | Exception handling and substitutes | Workflow | BE-04 |
| M08.01 | Chart of accounts | Accounts | BE-14 |
| M08.02 | Journals and reversals | Accounts | BE-14 |
| M08.03 | Receivables | Accounts | BE-14 |
| M08.04 | Payables | Accounts | BE-14 |
| M08.05 | Accruals and prepayments | Accounts | BE-14 |
| M08.06 | Currency revaluation | Accounts | BE-14 |
| M08.07 | Intercompany and consolidation | Accounts | BE-14 |
| M08.08 | Period close and statements | Accounts | BE-14 |
| M08.09 | Collections and payment promises | Accounts | BE-14 |
| M08.10 | Impairment and write-offs | Accounts | BE-14 |
| M08.11 | Revenue recognition schedules | Accounts | BE-14 |
| M08.12 | Cost allocation and overheads | Accounts | BE-14 |
| M09.01 | Registrations and tax rules | Tax | BE-14 |
| M09.02 | VAT and invoice validation | Tax | BE-14 |
| M09.03 | SSCL assessment | Tax | BE-14 |
| M09.04 | Withholding and certificates | Tax | BE-14 |
| M09.05 | Income tax workpapers | Tax | BE-14 |
| M09.06 | Returns and payments | Tax | BE-14 |
| M09.07 | Tax exceptions and amendments | Tax | BE-14 |
| M10.01 | Bank accounts and beneficiaries | Treasury | BE-14 |
| M10.02 | Cashbooks and petty cash | Treasury | BE-14 |
| M10.03 | Payment batches | Treasury | BE-14 |
| M10.04 | Transfers and cheques | Treasury | BE-14 |
| M10.05 | Bank reconciliation | Treasury | BE-14 |
| M10.06 | Loans and financing | Treasury | BE-14 |
| M10.07 | Cash forecasts | Treasury | BE-14 |
| M10.08 | Customer receipts and unapplied cash | Treasury | BE-14 |
| M10.09 | Bank guarantees | Treasury | BE-14 |
| M16.01 | Salary structures | Payroll | BE-06 |
| M16.02 | Loans and deductions | Payroll | BE-06 |
| M16.03 | Variable pay and arrears | Payroll | BE-06 |
| M16.04 | APIT | Payroll | BE-06 |
| M16.05 | EPF and ETF | Payroll | BE-06 |
| M16.06 | Payroll processing | Payroll | BE-06 |
| M16.07 | Payslips and disbursement | Payroll | BE-06 |
| M16.08 | Final pay and gratuity | Payroll | BE-06 |
| M16.09 | Statutory remittances | Payroll | BE-06 |
| M16.10 | Annual reconciliation and employee statements | Payroll | BE-06 |
| M22.01 | Lots serials and expiry | Inventory | BE-13 |
| M22.02 | Stock ledger | Inventory | BE-13 |
| M22.03 | Reservations | Inventory | BE-13 |
| M22.04 | Transfers and transit | Inventory | BE-13 |
| M22.05 | Costing and valuation | Inventory | BE-13 |
| M22.06 | Physical counts | Inventory | BE-13 |
| M22.07 | Replenishment | Inventory | BE-13 |
| M22.08 | Consignment ownership | Inventory | BE-13 |
| M22.09 | Kits and bundles | Inventory | BE-13 |
| M24.01 | Vehicle register | Transport | BE-08 |
| M24.02 | Driver qualifications | Transport | BE-08 |
| M24.03 | Routes and stops | Transport | BE-08 |
| M24.04 | Trips and load manifests | Transport | BE-08 |
| M24.05 | Proof of delivery | Transport | BE-08 |
| M24.06 | Fuel and operating costs | Transport | BE-08 |
| M24.07 | Cash on delivery | Transport | BE-08 |
| M24.08 | Carrier freight | Transport | BE-08 |
| M24.09 | Accidents and claims | Transport | BE-08 |
| M24.10 | Freight planning and route capacity | Transport | BE-08 |
| M25.01 | Equipment meters | Maintenance | BE-09 |
| M25.02 | Preventive schedules | Maintenance | BE-09 |
| M25.03 | Breakdowns and downtime | Maintenance | BE-09 |
| M25.04 | Work orders and spares | Maintenance | BE-09 |
| M25.05 | Shutdown planning | Maintenance | BE-09 |
| M31.01 | Risk and controls | Compliance | BE-17 |
| M31.02 | Policies and obligations | Compliance | BE-17 |
| M31.03 | Incidents and safety | Compliance | BE-17 |
| M31.04 | Audit and findings | Compliance | BE-17 |
| M31.05 | Privacy requests | Compliance | BE-17 |
| M31.06 | Audit trail and evidence | Compliance | BE-17 |
| M31.07 | Business continuity and recovery exercises | Compliance | BE-17 |
| M33.01 | API clients and scopes | Integrations | BE-15 |
| M33.02 | Webhooks and events | Integrations | BE-15 |
| M33.03 | CSV imports and mapping | Integrations | BE-15 |
| M33.04 | Bank and clock adapters | Integrations | BE-15 |
| M33.05 | Retries and reconciliation | Integrations | BE-15 |
| M33.06 | Transactional outbox | Integrations | BE-15 |
| M33.07 | Interface version changes | Integrations | BE-15 |

## P1 and P2

| ID | Feature | Register | Phase |
|---|---|---|---|
| G05 | Bookings and actual runs | P1 | BE-08 |
| G06 | Zero-use cancellation | P1 | BE-08 |
| G33 | Acting supervisors | P1 | BE-04 |
| G34 | Return or cancel a request | P1 | BE-08 |
| G36 | Daily close checks | P1 | BE-08 |
| G09 | Independent receiving | P1 | BE-13 |
| G25 | Lot and bin balances | P1 | BE-13 |
| G26 | Compatibility and substitutions | P1 | BE-13 |
| G27 | Quarantine decisions | P1 | BE-13 |
| G28 | Purchase order lines and revisions | P1 | BE-13 |
| G29 | Supplier register | P1 | BE-13 |
| G19 | Recurring service intervals | P1 | BE-09 |
| G20 | Workshop approval limits | P1 | BE-09 |
| G21 | Actual technician labour | P1 | BE-09 |
| G22 | Wheel positions and wear | P1 | BE-09 |
| G23 | Component recovery history | P1 | BE-09 |
| G16 | Fuel agreement terms | P1 | BE-14 |
| G17 | Prorated hire agreements | P1 | BE-14 |
| G18 | Owner remittance advice | P1 | BE-14 |
| G37 | Project shift targets | P1 | BE-14 |
| G38 | Time-based utilisation | P1 | BE-16 |
| G39 | Profit and asset returns | P1 | BE-14 |
| G40 | Consolidated client billing | P1 | BE-14 |
| G12 | Source-linked alert decisions | P1 | BE-16 |
| G35 | Privacy across reports | P1 | BE-04 |
| G41 | Shared report filters | P1 | BE-16 |
| G42 | Multilingual driver tasks | P1 | BE-08 |
| G49 | Paired GPS samples | P1 | BE-15 |
| G50 | Instrument tickets | P1 | BE-15 |
| G51 | Reminder delivery log | P1 | BE-15 |
| G52 | Accounting and payroll receipts | P1 | BE-15 |
| G24 | Recurring defects | P2 | BE-09 |
| G30 | QR blind count | P2 | BE-13 |
| G53 | Route and payload planning | P2 | BE-16 |
| G54 | Breakdown backtesting | P2 | BE-16 |

## Cross-cutting responsibilities

- BE-02 owns data history and database integrity throughout. BE-04 owns scope, approvals and audit checks for each domain.
- BE-05 owns organization, site and project master data. BE-11 owns SaaS directory and membership integration. BE-14 owns the commercial project ledger.
- Master plant identity and numbering belong to BE-07. Supplier identities, procurement and stock are shared by BE-07 and BE-13. Workshop costs flow from BE-09 to BE-14.
- Real device evidence stays open until authorized fixtures and provider contracts are available. BE-17 owns reconciliation, business acceptance and migration rehearsal. BE-18 owns release and rollback.
