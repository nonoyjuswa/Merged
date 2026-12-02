# JMMS Hardware – Goods Receiving integration

## Screens connected

1. `GoodsReceivingFrame` – loads the receipt register from `ReceivingService`, supports status filters, text search, refresh, item details and opening the receipt.
2. `NewReceivingFrame` – selects a registered supplier, active rack and registered products; supports multiple item rows; saves a Draft or submits a new receipt for review.
3. `ReceiptFrame` – displays one receipt and all its item rows; Draft receipts can be submitted, Pending Review receipts can be approved and posted, and Approved receipts can be posted. Posted receipts can be printed.

## One-to-many relationship

`goods_receiving.receiving_id` is the parent key. `goods_receiving_items.receiving_id` is a foreign key to it. Each header can therefore contain multiple product rows. A unique `(receiving_id, product_id)` key prevents duplicate product lines in one receipt.

## Stock posting

Only accepted quantities are added to stock. Posting is one database transaction and:

- increments `inventory.quantity` for the receipt's destination rack;
- increments `products.quantity` for the product total;
- inserts an `IN` row into `stock_movements`;
- changes the receipt status from `Approved` to `Posted`.

The row lock and status transition prevent the same receipt from being posted twice. Rejected quantities are recorded on the receipt but never increase stock.

## Setup

1. Back up your `myo_hardware` database.
2. In phpMyAdmin, select `myo_hardware`.
3. Import/run `receiving_migration.sql`.
4. Open the project in NetBeans and use **Clean and Build**.
5. Sign in, open **Goods Receiving**, click **+ New Receiving**, select a supplier and active rack, add one or more products, then save a Draft or Submit for Review.
6. Open the receipt from the register. Approve and post it to increase stock.

The project uses the employee ID from the authenticated desktop session to resolve `users.user_id` for the receiving header and stock ledger.

## Important

The SQL migration expects the existing `products`, `racks`, and `users` tables from the JMMS database. The inventory upsert requires a unique key on `(product_id, rack_id)`. If the migration reports duplicate product/rack rows, consolidate those rows before rerunning the unique-key step. No live MariaDB connection was available during source compilation, so run the workflow against a backup/test database first.
