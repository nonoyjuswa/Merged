-- JMMS Hardware: Stock Issuance and Stock Adjustment schema migration
-- Select myo_hardware in phpMyAdmin. Back up the database before running.
-- Issuance is stored as one header with rack-level item rows; all stock updates
-- are committed in a single DAO transaction.

CREATE TABLE IF NOT EXISTS stock_issuances (
    issuance_id INT NOT NULL AUTO_INCREMENT,
    issuance_no VARCHAR(30) NOT NULL,
    issuance_date DATE NOT NULL,
    issued_to VARCHAR(100) NOT NULL,
    purpose VARCHAR(255) NULL,
    issued_by INT NOT NULL,
    status ENUM('Posted','Cancelled') NOT NULL DEFAULT 'Posted',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (issuance_id),
    UNIQUE KEY uq_stock_issuance_no (issuance_no),
    KEY idx_stock_issuance_user (issued_by),
    CONSTRAINT fk_stock_issuance_user FOREIGN KEY (issued_by) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Compatibility: older iterations used reference_no instead of issuance_no.
SET @has_issuance_no = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema=DATABASE() AND table_name='stock_issuances' AND column_name='issuance_no');
SET @has_issuance_ref = (SELECT COUNT(*) FROM information_schema.columns WHERE table_schema=DATABASE() AND table_name='stock_issuances' AND column_name='reference_no');
SET @issuance_column_sql = IF(@has_issuance_no=0 AND @has_issuance_ref=1,
    'ALTER TABLE stock_issuances CHANGE COLUMN reference_no issuance_no VARCHAR(30) NOT NULL',
    IF(@has_issuance_no=0, 'ALTER TABLE stock_issuances ADD COLUMN issuance_no VARCHAR(30) NULL AFTER issuance_id',
       'SELECT ''issuance_no column already exists'' AS migration_note'));
PREPARE issuance_column_stmt FROM @issuance_column_sql;
EXECUTE issuance_column_stmt;
DEALLOCATE PREPARE issuance_column_stmt;

-- Older issuance item tables did not record which rack supplied the quantity.
-- Historical rows remain NULL (their original rack cannot be reconstructed);
-- all new rows written by the updated DAO always include rack_id.
CREATE TABLE IF NOT EXISTS stock_issuance_items (
    issuance_item_id INT NOT NULL AUTO_INCREMENT,
    issuance_id INT NOT NULL,
    product_id INT NOT NULL,
    rack_id INT NOT NULL,
    quantity INT NOT NULL,
    PRIMARY KEY (issuance_item_id),
    KEY idx_issuance_item_header (issuance_id),
    KEY idx_issuance_item_product (product_id),
    KEY idx_issuance_item_rack (rack_id),
    CONSTRAINT fk_issuance_item_header FOREIGN KEY (issuance_id) REFERENCES stock_issuances(issuance_id) ON DELETE CASCADE,
    CONSTRAINT fk_issuance_item_product FOREIGN KEY (product_id) REFERENCES products(product_id),
    CONSTRAINT fk_issuance_item_rack FOREIGN KEY (rack_id) REFERENCES racks(rack_id),
    CONSTRAINT chk_issuance_item_quantity CHECK (quantity > 0)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
ALTER TABLE stock_issuance_items ADD COLUMN IF NOT EXISTS rack_id INT NULL AFTER product_id;

-- The first-generation migration used UNIQUE(issuance_id, product_id). That
-- key blocks issuing one product from more than one rack in the same issuance.
SET @has_old_issuance_unique = (
    SELECT COUNT(*) FROM information_schema.statistics
    WHERE table_schema=DATABASE() AND table_name='stock_issuance_items'
      AND index_name='uq_issuance_product'
);
SET @drop_old_issuance_unique_sql = IF(@has_old_issuance_unique>0,
    'ALTER TABLE stock_issuance_items DROP INDEX uq_issuance_product',
    'SELECT ''legacy issuance uniqueness key is not present'' AS migration_note');
PREPARE drop_old_issuance_unique_stmt FROM @drop_old_issuance_unique_sql;
EXECUTE drop_old_issuance_unique_stmt;
DEALLOCATE PREPARE drop_old_issuance_unique_stmt;

-- One unique row per product/rack within an issuance supports split-rack picks.
SET @has_issuance_product_rack_unique = (
    SELECT COUNT(*) FROM information_schema.statistics
    WHERE table_schema=DATABASE() AND table_name='stock_issuance_items'
      AND index_name='uq_issuance_product_rack'
);
SET @add_issuance_product_rack_unique_sql = IF(@has_issuance_product_rack_unique=0,
    'ALTER TABLE stock_issuance_items ADD UNIQUE KEY uq_issuance_product_rack (issuance_id,product_id,rack_id)',
    'SELECT ''issuance product/rack unique key already exists'' AS migration_note');
PREPARE add_issuance_product_rack_unique_stmt FROM @add_issuance_product_rack_unique_sql;
EXECUTE add_issuance_product_rack_unique_stmt;
DEALLOCATE PREPARE add_issuance_product_rack_unique_stmt;

-- Add the rack foreign key when an old issuance_items table did not have it.
SET @has_issuance_rack_fk = (
    SELECT COUNT(*) FROM information_schema.key_column_usage
    WHERE table_schema=DATABASE() AND table_name='stock_issuance_items'
      AND column_name='rack_id' AND referenced_table_name='racks'
);
SET @add_issuance_rack_fk_sql = IF(@has_issuance_rack_fk=0,
    'ALTER TABLE stock_issuance_items ADD CONSTRAINT fk_issuance_item_rack FOREIGN KEY (rack_id) REFERENCES racks(rack_id)',
    'SELECT ''issuance rack foreign key already exists'' AS migration_note');
PREPARE add_issuance_rack_fk_stmt FROM @add_issuance_rack_fk_sql;
EXECUTE add_issuance_rack_fk_stmt;
DEALLOCATE PREPARE add_issuance_rack_fk_stmt;

CREATE TABLE IF NOT EXISTS stock_adjustments (
    adjustment_id INT NOT NULL AUTO_INCREMENT,
    reference_no VARCHAR(20) NOT NULL,
    rack_id INT NOT NULL,
    reason ENUM('Count discrepancy','Damaged goods','Loss','Found stock') NOT NULL,
    explanation TEXT NOT NULL,
    status ENUM('Draft','Pending Approval','Approved','Posted','Rejected') NOT NULL DEFAULT 'Draft',
    counted_by INT NOT NULL,
    approved_by INT NULL,
    review_note TEXT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    approved_at TIMESTAMP NULL DEFAULT NULL,
    posted_at TIMESTAMP NULL DEFAULT NULL,
    PRIMARY KEY (adjustment_id),
    UNIQUE KEY uq_stock_adjustment_reference (reference_no),
    KEY idx_stock_adjustment_rack (rack_id),
    KEY idx_stock_adjustment_counted_by (counted_by),
    KEY idx_stock_adjustment_approved_by (approved_by),
    CONSTRAINT fk_stock_adjustment_rack FOREIGN KEY (rack_id) REFERENCES racks(rack_id),
    CONSTRAINT fk_stock_adjustment_counted_by FOREIGN KEY (counted_by) REFERENCES users(user_id),
    CONSTRAINT fk_stock_adjustment_approved_by FOREIGN KEY (approved_by) REFERENCES users(user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

CREATE TABLE IF NOT EXISTS stock_adjustment_lines (
    line_id INT NOT NULL AUTO_INCREMENT,
    adjustment_id INT NOT NULL,
    product_id INT NOT NULL,
    system_qty INT NOT NULL,
    counted_qty INT NOT NULL,
    variance INT NOT NULL,
    PRIMARY KEY (line_id),
    UNIQUE KEY uq_adjustment_product (adjustment_id, product_id),
    KEY idx_stock_adjustment_line_product (product_id),
    CONSTRAINT fk_stock_adjustment_line_header FOREIGN KEY (adjustment_id) REFERENCES stock_adjustments(adjustment_id) ON DELETE CASCADE,
    CONSTRAINT fk_stock_adjustment_line_product FOREIGN KEY (product_id) REFERENCES products(product_id),
    CONSTRAINT chk_adjustment_quantities CHECK (system_qty >= 0 AND counted_qty >= 0 AND variance = counted_qty - system_qty)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- Make sure generated inventory IDs work and the product/rack pair is unique.
ALTER TABLE inventory MODIFY inventory_id INT NOT NULL AUTO_INCREMENT;
SET @has_inventory_pair_key = (
    SELECT COUNT(*) FROM information_schema.statistics
    WHERE table_schema=DATABASE() AND table_name='inventory' AND non_unique=0
    GROUP BY index_name
    HAVING SUM(column_name='product_id')=1 AND SUM(column_name='rack_id')=1 AND COUNT(*)=2
    LIMIT 1
);
SET @inventory_pair_sql = IF(COALESCE(@has_inventory_pair_key,0)=0,
    'ALTER TABLE inventory ADD UNIQUE KEY uq_product_rack (product_id,rack_id)',
    'SELECT ''inventory product/rack unique key already exists'' AS migration_note');
PREPARE inventory_pair_stmt FROM @inventory_pair_sql;
EXECUTE inventory_pair_stmt;
DEALLOCATE PREPARE inventory_pair_stmt;

SELECT 'Stock operations migration completed' AS result;
