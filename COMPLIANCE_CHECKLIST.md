# JMMS Hardware — Assessment Compliance Checklist

Based on `Project Assessment & Plan Requirments.docx`.

| Assessment requirement | Implementation in this delivery | Status / verification |
|---|---|---|
| At least three interconnected inventory sub-modules | Goods Receiving, Stock Issuance and Stock Adjustment update the same rack inventory, product totals and stock movement ledger | Implemented in source; live DB workflow not run here |
| Product Registry CRUD | Product model/DAO/service and PRODUCTS screen create, search, update and delete products | Implemented; live DB test pending |
| Supplier Registry CRUD | Supplier model/DAO/service and SUPPLIERS screen create, search, update and delete suppliers | Implemented; migration supplies missing columns/backfills legacy contact number |
| Employee Registry CRUD | Employee model/DAO/service and USERS screen create, search, update and delete employees | Implemented; migration supplies job position/contact number |
| Registries used by inventory modules | Receiving selects suppliers/products/racks from registry/database; issuance and adjustment load registered products/racks | Implemented in source |
| UI → Service → DAO → Database | GUI event handlers delegate to services; SQL is in DAO classes; DBConnection retains HikariCP | Implemented; GUI source scan found no direct SQL/connection use |
| One-to-many relationship | `goods_receiving` header has many `goods_receiving_items` child rows | Implemented with generated header ID and transactional save/post |
| HikariCP setup | Existing HikariCP `DBConnection` retained | Configuration present; actual runtime connection not verified here |
| Validation/business rules | Positive quantities, valid registered selections, duplicate prevention, stock checks, receiving accepted/rejected split, adjustment approval and stale-count checks | Implemented in services/DAOs |
| Receiving increases stock | Approved receiving post adds accepted quantities to rack inventory, product total and `IN` movement ledger | Implemented in DAO; live DB test pending |
| Issuance decreases stock | Issuance post locks/rechecks product and rack stock, allocates across racks, writes item/movement rows and subtracts product total | Implemented in DAO; live DB test pending |
| Adjustments correct stock | Approved adjustment post rechecks current rack quantity, applies variance and records movement | Implemented in DAO; live DB test pending |
| Transfer module SQL separation | Transfer SQL resides in StockTransferDAO and service methods are called by screens | Implemented; workflow does not physically move stock until warehouse/rack mapping is defined |
| Report per module + stock-on-hand | Reports for products, suppliers, employees, receiving, issuance, adjustment, transfer, stock-on-hand and movement ledger | Implemented; live report queries not run here |
| NetBeans GUI Builder forms | All 14 original `.form` files preserved byte-for-byte; generated `initComponents()` contents compared unchanged (line-ending normalization only) | Verified against input ZIP |
| Delivery SQL, compile check, checklist and unverified list | Three migration scripts, this checklist, `README_FINAL_DELIVERY.md`, Java compile check | Included |

## Remaining verification before submission

1. Run the migrations in order on a backup/test copy of `myo_hardware`.
2. In NetBeans, test Product, Supplier and Employee CRUD.
3. Test receiving: save a receipt with multiple items, submit, approve and post; verify product and rack quantities increase by accepted quantities only.
4. Test issuance: issue a quantity within stock and verify rack/product totals decrease; attempt to issue above available stock and confirm rejection. Include a product whose stock spans two racks to verify split-rack item rows.
5. Test adjustment: create a count discrepancy, submit, approve and post; verify stock totals and movement ledger.
6. Generate and print each report.
7. Treat Stock Transfer as a status/report workflow only until its warehouse-to-rack stock movement design is completed.

## Explicitly not verified in this environment

- SQL execution against MariaDB 10.4 / XAMPP.
- Full Maven build with real HikariCP and MariaDB JDBC driver artifacts.
- GUI behaviour on the user's local NetBeans/Windows machine.
- Physical stock movement through Stock Transfer.
- Password hashing / credential hardening.
