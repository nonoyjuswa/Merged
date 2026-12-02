-- JMMS Hardware: Goods Receiving module migration
-- Run this while the myo_hardware database is selected in phpMyAdmin.
-- A receipt is the parent record; goods_receiving_items contains one or many child rows.

CREATE TABLE IF NOT EXISTS goods_receiving (
    receiving_id INT NOT NULL AUTO_INCREMENT,
    reference_no VARCHAR(30) NOT NULL,
    supplier_id INT NULL,
    supplier_name VARCHAR(100) NOT NULL,
    delivery_reference VARCHAR(50) NULL,
    delivery_date DATE NOT NULL,
    rack_id INT NOT NULL,
    received_by INT NOT NULL,
    status ENUM('Draft','Pending Review','Approved','Rejected','Posted') NOT NULL DEFAULT 'Draft',
    review_note TEXT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    posted_at TIMESTAMP NULL DEFAULT NULL,
    PRIMARY KEY (receiving_id),
    UNIQUE KEY uq_goods_receiving_reference (reference_no),
    KEY idx_goods_receiving_status (status),
    KEY idx_goods_receiving_date (delivery_date),
    CONSTRAINT fk_goods_receiving_supplier FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id) ON DELETE SET NULL,
    CONSTRAINT fk_goods_receiving_rack FOREIGN KEY (rack_id) REFERENCES racks(rack_id),
    CONSTRAINT fk_goods_receiving_user FOREIGN KEY (received_by) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS goods_receiving_items (
    receiving_item_id INT NOT NULL AUTO_INCREMENT,
    receiving_id INT NOT NULL,
    product_id INT NOT NULL,
    delivered_qty INT NOT NULL,
    accepted_qty INT NOT NULL,
    rejected_qty INT NOT NULL,
    remarks TEXT NULL,
    PRIMARY KEY (receiving_item_id),
    UNIQUE KEY uq_receiving_product (receiving_id, product_id),
    KEY idx_receiving_items_product (product_id),
    CONSTRAINT fk_receiving_items_header FOREIGN KEY (receiving_id)
        REFERENCES goods_receiving(receiving_id) ON DELETE CASCADE,
    CONSTRAINT fk_receiving_items_product FOREIGN KEY (product_id)
        REFERENCES products(product_id),
    CONSTRAINT chk_receiving_delivered CHECK (delivered_qty > 0),
    CONSTRAINT chk_receiving_accepted CHECK (accepted_qty >= 0),
    CONSTRAINT chk_receiving_rejected CHECK (rejected_qty >= 0),
    CONSTRAINT chk_receiving_qty_split CHECK (accepted_qty + rejected_qty = delivered_qty)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Ensure existing receiving tables carry a supplier registry reference too.
ALTER TABLE goods_receiving ADD COLUMN IF NOT EXISTS supplier_id INT NULL AFTER reference_no;

-- The base database.sql export omits the inventory primary key/auto-increment definition.
-- Ensure inventory_id can be generated for new rack-stock rows.
SET @has_inventory_primary_key = (
    SELECT COUNT(*) FROM information_schema.table_constraints
    WHERE table_schema = DATABASE() AND table_name = 'inventory' AND constraint_type = 'PRIMARY KEY'
);
SET @inventory_pk_sql = IF(
    @has_inventory_primary_key = 0,
    'ALTER TABLE inventory MODIFY inventory_id INT NOT NULL AUTO_INCREMENT, ADD PRIMARY KEY (inventory_id)',
    'ALTER TABLE inventory MODIFY inventory_id INT NOT NULL AUTO_INCREMENT'
);
PREPARE inventory_pk_stmt FROM @inventory_pk_sql;
EXECUTE inventory_pk_stmt;
DEALLOCATE PREPARE inventory_pk_stmt;

-- Stock by rack must have one row per product/rack pair for atomic upsert increments.
-- If this ALTER reports duplicate product/rack rows, consolidate those duplicate rows first.
SET @has_inventory_pair_key = (
    SELECT COUNT(*) FROM information_schema.statistics
    WHERE table_schema = DATABASE()
      AND table_name = 'inventory'
      AND index_name IN ('uq_inventory_product_rack', 'uq_product_rack')
);
SET @inventory_key_sql = IF(
    @has_inventory_pair_key = 0,
    'ALTER TABLE inventory ADD UNIQUE KEY uq_inventory_product_rack (product_id, rack_id)',
    'SELECT ''inventory product/rack key already exists'' AS migration_note'
);
PREPARE inventory_key_stmt FROM @inventory_key_sql;
EXECUTE inventory_key_stmt;
DEALLOCATE PREPARE inventory_key_stmt;

-- Some project database exports do not include the movement ledger table.
CREATE TABLE IF NOT EXISTS stock_movements (
    movement_id BIGINT NOT NULL AUTO_INCREMENT,
    product_id INT NOT NULL,
    rack_id INT NOT NULL,
    user_id INT NOT NULL,
    movement_type ENUM('IN','OUT') NOT NULL,
    quantity INT NOT NULL,
    reference_no VARCHAR(50) NULL,
    remarks TEXT NULL,
    movement_date TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (movement_id),
    KEY idx_stock_movement_product (product_id),
    KEY idx_stock_movement_rack (rack_id),
    KEY idx_stock_movement_user (user_id),
    CONSTRAINT fk_receiving_movement_product FOREIGN KEY (product_id) REFERENCES products(product_id),
    CONSTRAINT fk_receiving_movement_rack FOREIGN KEY (rack_id) REFERENCES racks(rack_id),
    CONSTRAINT fk_receiving_movement_user FOREIGN KEY (user_id) REFERENCES users(user_id),
    CONSTRAINT chk_receiving_movement_qty CHECK (quantity > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

SELECT 'Goods Receiving migration completed' AS result;
