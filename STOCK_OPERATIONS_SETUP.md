# JMMS Hardware – Stock Operations Setup

## Stock Issuance

- The existing Stock Issuance form is connected to `StockIssuanceService` and `StockIssuanceDAO`.
- Product options load from the Product Registry; the displayed available quantity is the product's current total.
- Add Item validates positive whole-number quantities and prevents the pending issuance from exceeding the displayed stock.
- Save and Post creates one issuance header and one or more rack-level item rows in a single transaction.
- The DAO locks the product and inventory rows, rechecks the stock, allocates the issue across rack rows, decreases `inventory.quantity` and `products.quantity`, and writes matching `OUT` rows to `stock_movements`.
- If the rack-level inventory does not reconcile with the product total, or the stock changed before posting, the transaction rolls back.

The current schema uses `stock_issuances.issuance_no` and `stock_issuance_items.rack_id`. The migration aligns older versions of those tables and removes the former unique `(issuance_id, product_id)` index, since one product can be issued from multiple racks. The replacement unique index is `(issuance_id, product_id, rack_id)`.

## Stock Adjustment

- Adjustment drafts store a rack and the counted product quantities.
- Draft save checks that the recorded system quantities still match the current rack inventory and rejects duplicate products.
- Posting locks and rechecks the rack quantities. A stale count is rejected rather than applying an outdated variance.
- Positive/negative variances update rack inventory and product totals and write `IN`/`OUT` stock movements in one transaction.
- Approval and posting are restricted by the service to an Admin session.

## Stock Transfer

- Transfer list, draft detail, warehouse/product lookup, draft save/update, submit, status transitions, deletion, and report queries are handled through the DAO/service layers.
- The workflow validates required fields, non-empty item lines, unique products, positive quantities, distinct source/destination warehouses, and allowed status transitions.
- Product unit cost is sourced from `products.unit_price` because that is the field in the supplied database schema.

**Physical stock movement is not implemented for Stock Transfer.** The supplied schema does not provide a reliable warehouse-to-rack inventory mapping or an agreed dispatch/receipt posting rule. Transfer status changes therefore do not deduct or credit inventory. The assessment's recommended three graded inventory modules are Receiving, Issuance, and Adjustment; Transfer should be treated as an additional request/status/report workflow until that mapping is defined.

## Migration order

Back up the database first. In phpMyAdmin select `myo_hardware` and run:

1. `registry_migration.sql`
2. `receiving_migration.sql`
3. `stock_operations_migration.sql`

For a new database, import `database.sql` instead of applying migrations on top of an imported copy. Run the application against a test/backup database first and verify the workflows before using existing business data.
