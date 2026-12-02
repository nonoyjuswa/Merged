# JMMS Hardware – Registry Setup and Behavior

The Product, Supplier, and Employee Registry screens use separate model, DAO, and service layers. GUI event handlers call service methods; SQL remains in the DAO layer.

## Database setup

For an existing `myo_hardware` database, make a backup, select the database in phpMyAdmin, and run `registry_migration.sql`. The script:

- creates the `suppliers` table when it is absent;
- adds `contact_person`, `contact_number`, `status`, and `updated_at` to older supplier tables when missing;
- copies values from the legacy supplier `contact_no` field to `contact_number` where the new field is empty;
- adds `job_position` and `contact_number` to `users` when missing.

The script uses MariaDB's `ADD COLUMN IF NOT EXISTS` syntax. For a fresh database, import the root `database.sql` instead; it already contains the current registry columns.

## Registry behavior

- **PRODUCTS:** Create, search, select, update, and delete product master data. On-hand quantity is transaction-controlled and cannot be edited through the registry. Products with stock transaction history are protected from deletion. Active racks are loaded for selection.
- **SUPPLIERS:** Create, search by code/name/contact, update, and delete supplier records. Goods Receiving selects a registered supplier rather than relying on a manually typed supplier name.
- **USERS / Employee Registry:** Create, search by employee number/name/position/contact, update, and delete employee records. A new employee's login username is their employee number; the application generates and displays a temporary password once after creation. Existing roles are preserved when an employee is edited. Employees referenced by transaction history cannot be deleted.

## Security note

The legacy login schema stores passwords in plain text for compatibility with the supplied account data. Password hashing, forced password changes, and stronger account administration should be completed before production use.
