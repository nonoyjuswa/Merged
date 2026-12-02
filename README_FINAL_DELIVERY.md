# JMMS Hardware — Final Project Delivery

## Open and run in NetBeans

1. Extract this project ZIP.
2. In NetBeans 31, choose **File → Open Project** and select the extracted `functionkatanan` folder (the folder containing `pom.xml`).
3. Make sure the XAMPP MariaDB service is running.
4. Configure the database connection in `src/main/java/com/mycompany/myostockmanagement/db/DBConnection.java` if your local MariaDB credentials differ. The supplied defaults are:
   - URL: `jdbc:mariadb://localhost:3306/myo_hardware`
   - Username: `root`
   - Password: empty string
5. Import the database as described below.
6. Run the project. The application entry point is `com.mycompany.myostockmanagement.app.MyoStockManagement`.

## Database setup

### Fresh database

1. Create a database named `myo_hardware` in phpMyAdmin.
2. Select it and import `database.sql`.
3. The SQL file includes the registries, receiving, issuance, adjustment, transfer, inventory, rack and movement-ledger tables used by the root project.

### Existing database

Back up the database first. Select `myo_hardware` in phpMyAdmin and execute these scripts in order:

1. `registry_migration.sql`
2. `receiving_migration.sql`
3. `stock_operations_migration.sql`

The migrations align the supplier and employee registry columns, link receiving headers to a selected supplier, create/align the issuance and adjustment tables, support rack-level issuance item rows, and ensure inventory can create new product/rack rows. The issuance migration removes the old one-product-per-issuance unique key when present, because a single product may be issued from more than one rack.

Do not import `database.sql` over a database containing records unless you intend to replace its data. Back up first.

## Initial login

For the seeded database export:

- Employee ID: `ADM-001`
- Password: `admin123`

The login screen authenticates by employee ID, not the `username` column. Change the default password before using the system with real data. The current schema stores passwords in plain text to remain compatible with the supplied seeded accounts; this is a known security limitation.

## Implemented module behaviour

- Product Registry: create, search, update and delete products; stock quantity starts at zero and is changed through stock transactions.
- Supplier Registry: create, search, update and delete suppliers.
- Employee Registry: create, search, update and delete employee accounts, with a generated temporary password shown after creation.
- Goods Receiving: one receiving header has multiple item rows. Accepted quantities increase both rack inventory and the product total when an approved receipt is posted.
- Stock Issuance: adds multiple products to an issuance, checks positive quantities and current stock, allocates issue quantities across rack rows, and atomically decreases rack inventory and product totals when posted.
- Stock Adjustment: stores count lines, requires administrator review/approval before posting, rechecks the counted rack quantity and then applies the variance to rack inventory, product totals and the movement ledger.
- Stock Transfer: draft, submit, approval/rejection, in-transit, completion and report workflows use the DAO/service layers. **The transfer workflow does not yet move physical stock** because the supplied schema has no reliable warehouse-to-rack mapping or source/destination stock-dispatch rule. Do not treat transfer status as an inventory movement.
- Reports: Products, Suppliers, Employees, Goods Receiving, Stock Issuance, Stock Adjustment, Stock Transfer, Stock-on-Hand and Stock Movement Ledger reports. Each report supports refresh, sorting and printing.

## GUI preservation

All 14 original NetBeans `.form` files are included byte-for-byte unchanged. The generated `initComponents()` blocks were compared against the original ZIP and their contents are unchanged (one Java file had line-ending normalization only). Runtime wiring and report tabs were added outside the generated GUI builder sections.

## Verification and known limitations

- All Java source files compile with `javac` against the project AbsoluteLayout JAR and temporary HikariCP API stubs.
- Maven was not available in the build environment, and the actual HikariCP and MariaDB JDBC dependencies were not locally cached. This is a Java source compile check, not a full Maven/package build.
- No MariaDB server was available in the build environment, so SQL migrations and complete GUI/database workflows were not run against a live database. Apply the migrations to a backup/test database and test each workflow before submitting.
- Passwords are still plain text in the supplied legacy schema/login flow.
- Stock Transfer is a workflow/report module only until the warehouse/rack relationship and dispatch/receipt stock movement policy are defined.
