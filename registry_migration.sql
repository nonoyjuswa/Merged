-- JMMS Hardware: Product/Supplier/Employee registry schema alignment
-- Select myo_hardware in phpMyAdmin before executing. Back up the database first.

CREATE TABLE IF NOT EXISTS suppliers (
    supplier_id INT NOT NULL AUTO_INCREMENT,
    supplier_code VARCHAR(20) NOT NULL,
    supplier_name VARCHAR(100) NOT NULL,
    contact_person VARCHAR(100) NULL,
    contact_number VARCHAR(30) NULL,
    email VARCHAR(100) NULL,
    address VARCHAR(255) NULL,
    status ENUM('Active','Inactive') NOT NULL DEFAULT 'Active',
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (supplier_id),
    UNIQUE KEY uq_supplier_code (supplier_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- These columns are added safely when working with the older table versions.
ALTER TABLE suppliers ADD COLUMN IF NOT EXISTS contact_person VARCHAR(100) NULL;
ALTER TABLE suppliers ADD COLUMN IF NOT EXISTS contact_number VARCHAR(30) NULL;
ALTER TABLE suppliers ADD COLUMN IF NOT EXISTS status ENUM('Active','Inactive') NOT NULL DEFAULT 'Active';
ALTER TABLE suppliers ADD COLUMN IF NOT EXISTS updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP;


-- Copy phone values from the older contact_no column when it exists.
SET @has_legacy_supplier_phone = (
    SELECT COUNT(*) FROM information_schema.columns
    WHERE table_schema=DATABASE() AND table_name='suppliers' AND column_name='contact_no'
);
SET @supplier_phone_backfill_sql = IF(@has_legacy_supplier_phone=1,
    CONCAT('UPDATE suppliers SET contact_number=COALESCE(NULLIF(contact_number, ', CHAR(39), CHAR(39), '), contact_no) WHERE contact_number IS NULL OR contact_number=', CHAR(39), CHAR(39)),
    'SELECT ''no legacy supplier phone column to migrate'' AS migration_note');
PREPARE supplier_phone_backfill_stmt FROM @supplier_phone_backfill_sql;
EXECUTE supplier_phone_backfill_stmt;
DEALLOCATE PREPARE supplier_phone_backfill_stmt;

ALTER TABLE users ADD COLUMN IF NOT EXISTS job_position VARCHAR(100) NULL AFTER f_name;
ALTER TABLE users ADD COLUMN IF NOT EXISTS contact_number VARCHAR(30) NULL AFTER job_position;

SELECT 'Registry migration completed' AS result;
