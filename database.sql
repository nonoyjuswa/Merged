-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 01, 2026 at 02:31 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `myo_hardware`
--

-- --------------------------------------------------------

--
-- Table structure for table `goods_receiving`
--

CREATE TABLE `goods_receiving` (
  `receiving_id` int(11) NOT NULL,
  `reference_no` varchar(30) NOT NULL,
  `supplier_id` int(11) DEFAULT NULL,
  `supplier_name` varchar(100) NOT NULL,
  `delivery_reference` varchar(50) DEFAULT NULL,
  `delivery_date` date NOT NULL,
  `rack_id` int(11) NOT NULL,
  `received_by` int(11) NOT NULL,
  `status` enum('Draft','Pending Review','Approved','Rejected','Posted') NOT NULL DEFAULT 'Draft',
  `review_note` text DEFAULT NULL,
  `posted_at` datetime DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `goods_receiving_items`
--

CREATE TABLE `goods_receiving_items` (
  `receiving_item_id` int(11) NOT NULL,
  `receiving_id` int(11) NOT NULL,
  `product_id` int(11) NOT NULL,
  `delivered_qty` int(11) NOT NULL,
  `accepted_qty` int(11) NOT NULL DEFAULT 0,
  `rejected_qty` int(11) NOT NULL DEFAULT 0,
  `remarks` text DEFAULT NULL
) ;

-- --------------------------------------------------------

--
-- Table structure for table `inventory`
--

CREATE TABLE `inventory` (
  `inventory_id` int(11) NOT NULL,
  `product_id` int(11) NOT NULL,
  `rack_id` int(11) NOT NULL,
  `quantity` int(11) NOT NULL DEFAULT 0,
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ;

--
-- Dumping data for table `inventory`
--

INSERT INTO `inventory` (`inventory_id`, `product_id`, `rack_id`, `quantity`, `updated_at`) VALUES
(1, 3, 1, 5, '2026-10-21 19:55:00'),
(2, 4, 4, 20, '2026-10-22 04:06:17'),
(3, 1, 33, 50, '2026-10-22 04:03:01'),
(4, 2, 1, 17, '2026-10-22 04:36:10'),
(5, 5, 31, 18, '2026-10-22 04:05:46'),
(7, 3, 2, 20, '2026-10-22 04:06:16'),
(12, 10, 1, 15, '2026-10-27 04:14:39'),
(19, 1, 2, 3, '2026-10-27 04:16:57');

-- --------------------------------------------------------

--
-- Table structure for table `products`
--

CREATE TABLE `products` (
  `product_id` int(11) NOT NULL,
  `product_code` varchar(20) NOT NULL,
  `product_name` varchar(100) NOT NULL,
  `description` text DEFAULT NULL,
  `category` varchar(50) DEFAULT NULL,
  `unit` varchar(20) NOT NULL DEFAULT 'pcs',
  `quantity` int(11) NOT NULL DEFAULT 0,
  `reorder_level` int(11) NOT NULL DEFAULT 10,
  `rack_location` varchar(20) DEFAULT NULL,
  `unit_price` decimal(10,2) NOT NULL DEFAULT 0.00,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `products`
--

INSERT INTO `products` (`product_id`, `product_code`, `product_name`, `description`, `category`, `unit`, `quantity`, `reorder_level`, `rack_location`, `unit_price`, `created_at`, `updated_at`) VALUES
(1, 'SKU-001', 'Safety Helmet', NULL, 'Safety Equipment', 'pcs', 53, 10, 'C-03-3', 350.00, '2026-10-21 14:45:46', '2026-10-27 04:16:57'),
(2, 'SKU-002', 'Cordless Drill 18V', NULL, 'Power Tools', 'pcs', 17, 5, 'A-01-1', 2500.00, '2026-10-21 14:45:46', '2026-10-22 04:36:10'),
(3, 'SKU-003', 'Hex Bolt M8 (box of 100)', NULL, 'Fasteners', 'box', 25, 25, 'A-01-2', 180.00, '2026-10-21 14:45:46', '2026-10-21 19:55:00'),
(4, 'SKU-004', 'Safety Gloves, Large', NULL, 'Safety Equipment', 'pair', 20, 15, 'A-02-1', 120.00, '2026-10-21 14:45:46', '2026-10-21 20:04:59'),
(5, 'SKU-005', 'Extension Cord 10m', NULL, 'Electrical', 'pcs', 18, 20, 'C-03-1', 450.00, '2026-10-21 14:45:46', '2026-10-21 14:45:46'),
(10, 'SKU-010', 'Foil', NULL, NULL, 'pcs', 15, 5, 'A-01-1', 0.00, '2026-10-27 02:54:11', '2026-10-27 04:14:39');

-- --------------------------------------------------------

--
-- Table structure for table `racks`
--

CREATE TABLE `racks` (
  `rack_id` int(11) NOT NULL,
  `rack_code` varchar(20) NOT NULL,
  `zone` varchar(20) NOT NULL,
  `rack_name` varchar(100) DEFAULT NULL,
  `description` text DEFAULT NULL,
  `status` enum('Active','Inactive') DEFAULT 'Active',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `racks`
--

INSERT INTO `racks` (`rack_id`, `rack_code`, `zone`, `rack_name`, `description`, `status`, `created_at`) VALUES
(1, 'A-01-1', 'A', 'Rack A01 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(2, 'A-01-2', 'A', 'Rack A01 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(3, 'A-01-3', 'A', 'Rack A01 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(4, 'A-02-1', 'A', 'Rack A02 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(5, 'A-02-2', 'A', 'Rack A02 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(6, 'A-02-3', 'A', 'Rack A02 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(7, 'A-03-1', 'A', 'Rack A03 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(8, 'A-03-2', 'A', 'Rack A03 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(9, 'A-03-3', 'A', 'Rack A03 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(10, 'A-04-1', 'A', 'Rack A04 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(11, 'A-04-2', 'A', 'Rack A04 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(12, 'A-04-3', 'A', 'Rack A04 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(13, 'B-01-1', 'B', 'Rack B01 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(14, 'B-01-2', 'B', 'Rack B01 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(15, 'B-01-3', 'B', 'Rack B01 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(16, 'B-02-1', 'B', 'Rack B02 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(17, 'B-02-2', 'B', 'Rack B02 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(18, 'B-02-3', 'B', 'Rack B02 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(19, 'B-03-1', 'B', 'Rack B03 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(20, 'B-03-2', 'B', 'Rack B03 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(21, 'B-03-3', 'B', 'Rack B03 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(22, 'B-04-1', 'B', 'Rack B04 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(23, 'B-04-2', 'B', 'Rack B04 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(24, 'B-04-3', 'B', 'Rack B04 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(25, 'C-01-1', 'C', 'Rack C01 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(26, 'C-01-2', 'C', 'Rack C01 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(27, 'C-01-3', 'C', 'Rack C01 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(28, 'C-02-1', 'C', 'Rack C02 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(29, 'C-02-2', 'C', 'Rack C02 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(30, 'C-02-3', 'C', 'Rack C02 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(31, 'C-03-1', 'C', 'Rack C03 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(32, 'C-03-2', 'C', 'Rack C03 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(33, 'C-03-3', 'C', 'Rack C03 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03'),
(34, 'C-04-1', 'C', 'Rack C04 - Shelf 1', NULL, 'Active', '2026-10-21 14:48:03'),
(35, 'C-04-2', 'C', 'Rack C04 - Shelf 2', NULL, 'Active', '2026-10-21 14:48:03'),
(36, 'C-04-3', 'C', 'Rack C04 - Shelf 3', NULL, 'Active', '2026-10-21 14:48:03');

-- --------------------------------------------------------

--
-- Table structure for table `stock_adjustments`
--

CREATE TABLE `stock_adjustments` (
  `adjustment_id` int(11) NOT NULL,
  `reference_no` varchar(20) NOT NULL,
  `rack_id` int(11) NOT NULL,
  `reason` enum('Count discrepancy','Damaged goods','Loss','Found stock') NOT NULL,
  `explanation` text NOT NULL,
  `status` enum('Draft','Pending Approval','Approved','Posted','Rejected') NOT NULL DEFAULT 'Draft',
  `counted_by` int(11) NOT NULL,
  `approved_by` int(11) DEFAULT NULL,
  `review_note` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `approved_at` timestamp NULL DEFAULT NULL,
  `posted_at` timestamp NULL DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `stock_adjustment_lines`
--

CREATE TABLE `stock_adjustment_lines` (
  `line_id` int(11) NOT NULL,
  `adjustment_id` int(11) NOT NULL,
  `product_id` int(11) NOT NULL,
  `system_qty` int(11) NOT NULL,
  `counted_qty` int(11) NOT NULL,
  `variance` int(11) NOT NULL
) ;

-- --------------------------------------------------------

--
-- Table structure for table `stock_issuances`
--

CREATE TABLE `stock_issuances` (
  `issuance_id` int(11) NOT NULL,
  `issuance_no` varchar(30) NOT NULL,
  `issuance_date` date NOT NULL,
  `issued_to` varchar(100) NOT NULL,
  `purpose` varchar(255) DEFAULT NULL,
  `issued_by` int(11) NOT NULL,
  `status` enum('Posted','Cancelled') NOT NULL DEFAULT 'Posted',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `stock_issuance_items`
--

CREATE TABLE `stock_issuance_items` (
  `issuance_item_id` int(11) NOT NULL,
  `issuance_id` int(11) NOT NULL,
  `product_id` int(11) NOT NULL,
  `rack_id` int(11) NOT NULL,
  `quantity` int(11) NOT NULL
) ;

-- --------------------------------------------------------

--
-- Table structure for table `stock_movements`
--

CREATE TABLE `stock_movements` (
  `movement_id` bigint(20) NOT NULL,
  `product_id` int(11) NOT NULL,
  `rack_id` int(11) NOT NULL,
  `user_id` int(11) NOT NULL,
  `movement_type` enum('IN','OUT') NOT NULL,
  `quantity` int(11) NOT NULL,
  `reference_no` varchar(50) DEFAULT NULL,
  `remarks` text DEFAULT NULL,
  `movement_date` timestamp NOT NULL DEFAULT current_timestamp()
) ;

--
-- Dumping data for table `stock_movements`
--

INSERT INTO `stock_movements` (`movement_id`, `product_id`, `rack_id`, `user_id`, `movement_type`, `quantity`, `reference_no`, `remarks`, `movement_date`) VALUES
(1, 1, 3, 1, 'IN', 10, 'SI-0001', 'Initial stock received', '2026-10-21 01:00:00'),
(2, 2, 1, 1, 'IN', 5, 'SI-0002', 'New cordless drills received', '2026-10-21 01:30:00'),
(3, 3, 2, 2, 'OUT', 2, 'SO-0001', 'Issued hex bolts', '2026-10-21 02:00:00'),
(4, 4, 4, 3, 'OUT', 3, 'SO-0002', 'Issued safety gloves', '2026-10-21 02:30:00'),
(5, 5, 31, 4, 'IN', 5, 'SI-0003', 'Extension cords received', '2026-10-21 03:00:00'),
(6, 3, 1, 1, 'IN', 5, '0001', 'from crush', '2026-10-21 19:55:00'),
(7, 4, 4, 1, 'IN', 12, '003', 'clean first', '2026-10-21 20:04:59'),
(9, 2, 1, 1, 'OUT', 5, '001', 'sale', '2026-10-22 04:32:07'),
(10, 2, 1, 1, 'OUT', 3, '101', 'sale', '2026-10-22 04:36:10'),
(11, 10, 1, 1, 'IN', 5, NULL, 'Initial stock', '2026-10-27 02:54:11'),
(12, 10, 1, 1, 'IN', 5, NULL, 'Stock added from Inventory screen', '2026-10-27 03:12:04'),
(13, 10, 1, 1, 'OUT', 10, '00143', 'sell', '2026-10-27 03:16:51'),
(14, 10, 1, 1, 'IN', 5, NULL, 'Stock added from Inventory screen', '2026-10-27 03:28:24'),
(15, 10, 1, 1, 'IN', 5, NULL, 'Stock added from Inventory screen', '2026-10-27 03:34:13'),
(16, 10, 1, 1, 'IN', 5, NULL, 'Stock added from Inventory screen', '2026-10-27 04:14:39'),
(17, 1, 2, 1, 'IN', 3, '001', 'sell', '2026-10-27 04:16:57');

-- --------------------------------------------------------

--
-- Table structure for table `stock_transfers`
--

CREATE TABLE `stock_transfers` (
  `transfer_id` int(11) NOT NULL,
  `transfer_no` varchar(30) NOT NULL,
  `source_warehouse_id` int(11) NOT NULL,
  `destination_warehouse_id` int(11) NOT NULL,
  `transfer_date` datetime DEFAULT current_timestamp(),
  `requested_by` varchar(100) NOT NULL,
  `approved_by` varchar(100) DEFAULT NULL,
  `status` enum('DRAFT','PENDING','APPROVED','IN TRANSIT','COMPLETED','REJECTED','CANCELLED') DEFAULT 'PENDING',
  `remarks` text DEFAULT NULL,
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  `total_products` int(11) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `stock_transfers`
--

INSERT INTO `stock_transfers` (`transfer_id`, `transfer_no`, `source_warehouse_id`, `destination_warehouse_id`, `transfer_date`, `requested_by`, `approved_by`, `status`, `remarks`, `created_at`, `updated_at`, `total_products`) VALUES
(1, 'TRF-001', 1, 2, '2026-11-25 09:00:00', 'Sansan', 'Admin', 'COMPLETED', 'Transfer of construction materials to Warehouse 2', '2026-11-28 23:00:10', '2026-11-29 04:53:00', 3),
(2, 'TRF-002', 1, 3, '2026-11-26 10:30:00', 'Sansan', 'Admin', 'COMPLETED', 'Restocking hardware supplies at Warehouse 3', '2026-11-28 23:00:10', '2026-11-28 23:03:45', 2),
(3, 'TRF-003', 2, 3, '2026-11-27 13:45:00', 'Sansan', 'Admin', 'COMPLETED', 'Transfer of electrical supplies to Warehouse 3', '2026-11-28 23:00:10', '2026-11-29 04:56:50', 4),
(7, 'TRF-004', 1, 2, '2026-11-29 18:54:52', 'Shean', NULL, 'DRAFT', 'GOod', '2026-11-29 02:55:24', '2026-11-29 02:55:24', 2),
(8, 'TRF-008', 1, 2, '2026-11-29 18:54:52', 'Shean', NULL, 'IN TRANSIT', 'Lezzgoo', '2026-11-29 04:14:58', '2026-11-29 04:34:12', 2);

-- --------------------------------------------------------

--
-- Table structure for table `stock_transfer_items`
--

CREATE TABLE `stock_transfer_items` (
  `transfer_item_id` int(11) NOT NULL,
  `transfer_id` int(11) NOT NULL,
  `product_id` int(11) NOT NULL,
  `quantity` int(11) NOT NULL,
  `received_quantity` int(11) DEFAULT 0,
  `unit_cost` decimal(12,2) DEFAULT 0.00,
  `subtotal` decimal(12,2) DEFAULT 0.00,
  `remarks` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `stock_transfer_items`
--

INSERT INTO `stock_transfer_items` (`transfer_item_id`, `transfer_id`, `product_id`, `quantity`, `received_quantity`, `unit_cost`, `subtotal`, `remarks`) VALUES
(1, 1, 1, 10, 0, 150.00, 1500.00, NULL),
(2, 1, 2, 5, 0, 250.00, 1250.00, NULL),
(3, 1, 3, 8, 0, 75.00, 600.00, NULL),
(4, 2, 4, 15, 15, 100.00, 1500.00, NULL),
(5, 2, 5, 10, 10, 200.00, 2000.00, NULL),
(6, 3, 1, 20, 0, 150.00, 3000.00, NULL),
(7, 3, 3, 12, 0, 75.00, 900.00, NULL),
(8, 3, 5, 6, 0, 200.00, 1200.00, NULL),
(9, 1, 1, 10, 0, 350.00, 3500.00, NULL),
(10, 1, 2, 3, 0, 2500.00, 7500.00, NULL),
(11, 1, 3, 5, 0, 180.00, 900.00, NULL),
(12, 2, 4, 5, 5, 120.00, 600.00, NULL),
(13, 2, 5, 4, 4, 450.00, 1800.00, NULL),
(14, 3, 1, 8, 0, 350.00, 2800.00, NULL),
(15, 3, 3, 10, 0, 180.00, 1800.00, NULL),
(16, 3, 10, 5, 0, 0.00, 0.00, NULL),
(17, 7, 4, 2, 0, 120.00, 240.00, NULL),
(18, 7, 1, 1, 0, 350.00, 350.00, NULL),
(20, 8, 4, 2, 0, 120.00, 240.00, NULL),
(21, 8, 1, 1, 0, 350.00, 350.00, NULL);

-- --------------------------------------------------------

--
-- Table structure for table `suppliers`
--

CREATE TABLE `suppliers` (
  `supplier_id` int(11) NOT NULL,
  `supplier_code` varchar(20) NOT NULL,
  `supplier_name` varchar(100) NOT NULL,
  `contact_no` varchar(30) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `status` enum('Active','Inactive') NOT NULL DEFAULT 'Active',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `updated_at` timestamp NOT NULL DEFAULT current_timestamp() ON UPDATE current_timestamp(),
  `contact_person` varchar(100) DEFAULT NULL,
  `contact_number` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `suppliers`
--

INSERT INTO `suppliers` (`supplier_id`, `supplier_code`, `supplier_name`, `contact_no`, `email`, `address`, `status`, `created_at`, `updated_at`, `contact_person`, `contact_number`) VALUES
(1, 'SUP-001', 'Iloilo Hardware Traders', '09171234567', 'sales@iloilohardware.example', 'enter complete address', 'Active', '2026-12-01 12:50:59', '2026-12-01 13:24:56', 'James A', '09263782987'),
(2, 'SUP-002', 'Panay Tools and Supply', '09281234567', 'orders@panaytools.example', 'enter complete address', 'Active', '2026-12-01 12:50:59', '2026-12-01 13:25:16', 'myo gwapa', '09856473837'),
(3, 'SUP-003', 'Visayas Safety Gear Inc.', '09391234567', 'info@visayassafety.example', 'enter complete address', 'Active', '2026-12-01 12:50:59', '2026-12-01 13:25:54', 'sheana', '09743857363');

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL,
  `employee_id` varchar(20) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `f_name` varchar(100) NOT NULL,
  `role` enum('Admin','Employee') DEFAULT 'Employee',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `job_position` varchar(100) DEFAULT NULL,
  `contact_number` varchar(30) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`user_id`, `employee_id`, `username`, `password`, `f_name`, `role`, `created_at`, `job_position`) VALUES
(1, 'ADM-001', 'admin', 'admin123', 'Angelee Tabia', 'Admin', '2026-10-21 14:50:56', NULL),
(2, 'EMP-001', 'employee1', 'emp123', 'Dayniel Baitan', 'Employee', '2026-10-21 14:50:56', NULL),
(3, 'EMP-002', 'employee2', 'emp123', 'Emmarie Salabia', 'Employee', '2026-10-21 14:50:56', NULL),
(4, 'EMP-003', 'employee3', 'emp123', 'Adrian Mallorca', 'Employee', '2026-10-21 14:50:56', NULL),
(5, 'ADM-002', 'admin2', 'admin123', 'Second Admin', 'Admin', '2026-11-28 21:17:18', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `warehouses`
--

CREATE TABLE `warehouses` (
  `warehouse_id` int(11) NOT NULL,
  `warehouse_name` varchar(100) NOT NULL,
  `location` varchar(255) DEFAULT NULL,
  `status` enum('ACTIVE','INACTIVE') DEFAULT 'ACTIVE'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `warehouses`
--

INSERT INTO `warehouses` (`warehouse_id`, `warehouse_name`, `location`, `status`) VALUES
(1, 'Main Warehouse', 'Iloilo City', 'ACTIVE'),
(2, 'Branch Warehouse 1', 'Pavia', 'ACTIVE'),
(3, 'Branch Warehouse 2', 'Oton', 'ACTIVE');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `goods_receiving`
--
ALTER TABLE `goods_receiving`
  ADD PRIMARY KEY (`receiving_id`),
  ADD UNIQUE KEY `uq_receiving_ref` (`reference_no`),
  ADD KEY `fk_gr_supplier` (`supplier_id`),
  ADD KEY `fk_gr_rack` (`rack_id`),
  ADD KEY `fk_gr_user` (`received_by`);

--
-- Indexes for table `goods_receiving_items`
--
ALTER TABLE `goods_receiving_items`
  ADD PRIMARY KEY (`receiving_item_id`),
  ADD KEY `fk_gri_receiving` (`receiving_id`),
  ADD KEY `fk_gri_product` (`product_id`);

--
-- Indexes for table `inventory`
--
ALTER TABLE `inventory`
  ADD PRIMARY KEY (`inventory_id`),
  ADD UNIQUE KEY `uq_product_rack` (`product_id`,`rack_id`),
  ADD KEY `fk_inventory_rack` (`rack_id`);

--
-- Indexes for table `products`
--
ALTER TABLE `products`
  ADD PRIMARY KEY (`product_id`),
  ADD UNIQUE KEY `product_code` (`product_code`),
  ADD UNIQUE KEY `uq_product_name` (`product_name`);

--
-- Indexes for table `racks`
--
ALTER TABLE `racks`
  ADD PRIMARY KEY (`rack_id`),
  ADD UNIQUE KEY `rack_code` (`rack_code`);

--
-- Indexes for table `stock_adjustments`
--
ALTER TABLE `stock_adjustments`
  ADD PRIMARY KEY (`adjustment_id`),
  ADD UNIQUE KEY `reference_no` (`reference_no`),
  ADD KEY `fk_stock_adjustment_rack` (`rack_id`),
  ADD KEY `fk_stock_adjustment_counted_by` (`counted_by`),
  ADD KEY `fk_stock_adjustment_approved_by` (`approved_by`);

--
-- Indexes for table `stock_adjustment_lines`
--
ALTER TABLE `stock_adjustment_lines`
  ADD PRIMARY KEY (`line_id`),
  ADD UNIQUE KEY `uq_adjustment_product` (`adjustment_id`,`product_id`),
  ADD KEY `fk_stock_adjustment_line_product` (`product_id`);

--
-- Indexes for table `stock_issuances`
--
ALTER TABLE `stock_issuances`
  ADD PRIMARY KEY (`issuance_id`),
  ADD UNIQUE KEY `uq_issuance_no` (`issuance_no`),
  ADD KEY `fk_si_user` (`issued_by`);

--
-- Indexes for table `stock_issuance_items`
--
ALTER TABLE `stock_issuance_items`
  ADD PRIMARY KEY (`issuance_item_id`),
  ADD KEY `fk_sii_issuance` (`issuance_id`),
  ADD KEY `fk_sii_product` (`product_id`),
  ADD KEY `fk_sii_rack` (`rack_id`);

--
-- Indexes for table `stock_movements`
--
ALTER TABLE `stock_movements`
  ADD PRIMARY KEY (`movement_id`),
  ADD KEY `fk_movement_product` (`product_id`),
  ADD KEY `fk_movement_rack` (`rack_id`),
  ADD KEY `fk_movement_user` (`user_id`);

--
-- Indexes for table `stock_transfers`
--
ALTER TABLE `stock_transfers`
  ADD PRIMARY KEY (`transfer_id`),
  ADD UNIQUE KEY `transfer_no` (`transfer_no`),
  ADD KEY `fk_transfer_source` (`source_warehouse_id`),
  ADD KEY `fk_transfer_dest` (`destination_warehouse_id`);

--
-- Indexes for table `stock_transfer_items`
--
ALTER TABLE `stock_transfer_items`
  ADD PRIMARY KEY (`transfer_item_id`),
  ADD KEY `fk_transfer_items` (`transfer_id`),
  ADD KEY `fk_transfer_item_product` (`product_id`);

--
-- Indexes for table `suppliers`
--
ALTER TABLE `suppliers`
  ADD PRIMARY KEY (`supplier_id`),
  ADD UNIQUE KEY `uq_supplier_code` (`supplier_code`),
  ADD UNIQUE KEY `uq_supplier_name` (`supplier_name`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`user_id`),
  ADD UNIQUE KEY `employee_id` (`employee_id`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indexes for table `warehouses`
--
ALTER TABLE `warehouses`
  ADD PRIMARY KEY (`warehouse_id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `goods_receiving`
--
ALTER TABLE `goods_receiving`
  MODIFY `receiving_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `goods_receiving_items`
--
ALTER TABLE `goods_receiving_items`
  MODIFY `receiving_item_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `inventory`
--
ALTER TABLE `inventory`
  MODIFY `inventory_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `products`
--
ALTER TABLE `products`
  MODIFY `product_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=13;

--
-- AUTO_INCREMENT for table `racks`
--
ALTER TABLE `racks`
  MODIFY `rack_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=37;

--
-- AUTO_INCREMENT for table `stock_adjustments`
--
ALTER TABLE `stock_adjustments`
  MODIFY `adjustment_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `stock_adjustment_lines`
--
ALTER TABLE `stock_adjustment_lines`
  MODIFY `line_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `stock_issuances`
--
ALTER TABLE `stock_issuances`
  MODIFY `issuance_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `stock_issuance_items`
--
ALTER TABLE `stock_issuance_items`
  MODIFY `issuance_item_id` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `stock_movements`
--
ALTER TABLE `stock_movements`
  MODIFY `movement_id` bigint(20) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `stock_transfers`
--
ALTER TABLE `stock_transfers`
  MODIFY `transfer_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT for table `stock_transfer_items`
--
ALTER TABLE `stock_transfer_items`
  MODIFY `transfer_item_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=22;

--
-- AUTO_INCREMENT for table `suppliers`
--
ALTER TABLE `suppliers`
  MODIFY `supplier_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `user_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `warehouses`
--
ALTER TABLE `warehouses`
  MODIFY `warehouse_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `goods_receiving`
--
ALTER TABLE `goods_receiving`
  ADD CONSTRAINT `fk_gr_rack` FOREIGN KEY (`rack_id`) REFERENCES `racks` (`rack_id`),
  ADD CONSTRAINT `fk_gr_supplier` FOREIGN KEY (`supplier_id`) REFERENCES `suppliers` (`supplier_id`) ON DELETE SET NULL,
  ADD CONSTRAINT `fk_gr_user` FOREIGN KEY (`received_by`) REFERENCES `users` (`user_id`);

--
-- Constraints for table `goods_receiving_items`
--
ALTER TABLE `goods_receiving_items`
  ADD CONSTRAINT `fk_gri_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`product_id`),
  ADD CONSTRAINT `fk_gri_receiving` FOREIGN KEY (`receiving_id`) REFERENCES `goods_receiving` (`receiving_id`) ON DELETE CASCADE;

--
-- Constraints for table `inventory`
--
ALTER TABLE `inventory`
  ADD CONSTRAINT `fk_inventory_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`product_id`),
  ADD CONSTRAINT `fk_inventory_rack` FOREIGN KEY (`rack_id`) REFERENCES `racks` (`rack_id`);

--
-- Constraints for table `stock_adjustments`
--
ALTER TABLE `stock_adjustments`
  ADD CONSTRAINT `fk_stock_adjustment_approved_by` FOREIGN KEY (`approved_by`) REFERENCES `users` (`user_id`),
  ADD CONSTRAINT `fk_stock_adjustment_counted_by` FOREIGN KEY (`counted_by`) REFERENCES `users` (`user_id`),
  ADD CONSTRAINT `fk_stock_adjustment_rack` FOREIGN KEY (`rack_id`) REFERENCES `racks` (`rack_id`);

--
-- Constraints for table `stock_adjustment_lines`
--
ALTER TABLE `stock_adjustment_lines`
  ADD CONSTRAINT `fk_stock_adjustment_line_adjustment` FOREIGN KEY (`adjustment_id`) REFERENCES `stock_adjustments` (`adjustment_id`),
  ADD CONSTRAINT `fk_stock_adjustment_line_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`product_id`);

--
-- Constraints for table `stock_issuances`
--
ALTER TABLE `stock_issuances`
  ADD CONSTRAINT `fk_si_user` FOREIGN KEY (`issued_by`) REFERENCES `users` (`user_id`);

--
-- Constraints for table `stock_issuance_items`
--
ALTER TABLE `stock_issuance_items`
  ADD CONSTRAINT `fk_sii_issuance` FOREIGN KEY (`issuance_id`) REFERENCES `stock_issuances` (`issuance_id`) ON DELETE CASCADE,
  ADD CONSTRAINT `fk_sii_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`product_id`),
  ADD CONSTRAINT `fk_sii_rack` FOREIGN KEY (`rack_id`) REFERENCES `racks` (`rack_id`);

--
-- Constraints for table `stock_movements`
--
ALTER TABLE `stock_movements`
  ADD CONSTRAINT `fk_movement_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`product_id`),
  ADD CONSTRAINT `fk_movement_rack` FOREIGN KEY (`rack_id`) REFERENCES `racks` (`rack_id`),
  ADD CONSTRAINT `fk_movement_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`user_id`);

--
-- Constraints for table `stock_transfers`
--
ALTER TABLE `stock_transfers`
  ADD CONSTRAINT `fk_transfer_dest` FOREIGN KEY (`destination_warehouse_id`) REFERENCES `warehouses` (`warehouse_id`),
  ADD CONSTRAINT `fk_transfer_source` FOREIGN KEY (`source_warehouse_id`) REFERENCES `warehouses` (`warehouse_id`);

--
-- Constraints for table `stock_transfer_items`
--
ALTER TABLE `stock_transfer_items`
  ADD CONSTRAINT `fk_transfer_item_product` FOREIGN KEY (`product_id`) REFERENCES `products` (`product_id`),
  ADD CONSTRAINT `fk_transfer_items` FOREIGN KEY (`transfer_id`) REFERENCES `stock_transfers` (`transfer_id`) ON DELETE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
