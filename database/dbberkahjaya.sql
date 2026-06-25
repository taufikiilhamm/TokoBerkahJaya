-- ============================================
-- DATABASE: dbberkahjaya
-- Sistem Penjualan Toko Berkah Jaya
-- ============================================

CREATE DATABASE IF NOT EXISTS dbberkahjaya;
USE dbberkahjaya;

-- ============================================
-- TABEL KATEGORI
-- ============================================
CREATE TABLE IF NOT EXISTS tb_kategori (
    id_kategori VARCHAR(10) PRIMARY KEY,
    nama_kategori VARCHAR(100) NOT NULL
) ENGINE=InnoDB;

-- ============================================
-- TABEL BARANG
-- ============================================
CREATE TABLE IF NOT EXISTS tb_barang (
    id_barang VARCHAR(10) PRIMARY KEY,
    id_kategori VARCHAR(10) NOT NULL,
    nama_barang VARCHAR(100) NOT NULL,
    satuan VARCHAR(30) NOT NULL,
    harga_jual DOUBLE NOT NULL DEFAULT 0,
    stok INT NOT NULL DEFAULT 0,
    FOREIGN KEY (id_kategori) REFERENCES tb_kategori(id_kategori)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================
-- TABEL CUSTOMER
-- ============================================
CREATE TABLE IF NOT EXISTS tb_customer (
    id_customer VARCHAR(10) PRIMARY KEY,
    nama_customer VARCHAR(100) NOT NULL,
    alamat TEXT,
    telepon VARCHAR(20)
) ENGINE=InnoDB;

-- ============================================
-- TABEL USER
-- ============================================
CREATE TABLE IF NOT EXISTS tb_user (
    id_user INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    nama_lengkap VARCHAR(100) NOT NULL,
    level VARCHAR(20) NOT NULL DEFAULT 'Kasir'
) ENGINE=InnoDB;

-- ============================================
-- TABEL PENJUALAN
-- ============================================
CREATE TABLE IF NOT EXISTS tb_penjualan (
    id_jual INT AUTO_INCREMENT PRIMARY KEY,
    no_faktur VARCHAR(30) NOT NULL UNIQUE,
    tgl_transaksi DATE NOT NULL,
    id_customer VARCHAR(10) NOT NULL,
    total_bayar DOUBLE NOT NULL DEFAULT 0,
    id_user INT NOT NULL,
    FOREIGN KEY (id_customer) REFERENCES tb_customer(id_customer)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    FOREIGN KEY (id_user) REFERENCES tb_user(id_user)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================
-- TABEL DETAIL PENJUALAN
-- ============================================
CREATE TABLE IF NOT EXISTS tb_detail_penjualan (
    id_detail INT AUTO_INCREMENT PRIMARY KEY,
    id_jual INT NOT NULL,
    id_barang VARCHAR(10) NOT NULL,
    harga_satuan DOUBLE NOT NULL DEFAULT 0,
    jumlah_beli INT NOT NULL DEFAULT 0,
    subtotal DOUBLE NOT NULL DEFAULT 0,
    FOREIGN KEY (id_jual) REFERENCES tb_penjualan(id_jual)
        ON UPDATE CASCADE ON DELETE CASCADE,
    FOREIGN KEY (id_barang) REFERENCES tb_barang(id_barang)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ENGINE=InnoDB;

-- ============================================
-- DATA SAMPLE
-- ============================================

-- User
INSERT INTO tb_user (username, password, nama_lengkap, level) VALUES
('admin', 'admin', 'Administrator', 'Admin'),
('kasir', '123', 'Kasir', 'Kasir');

-- Kategori
INSERT INTO tb_kategori VALUES
('KTG001', 'Makanan'),
('KTG002', 'Minuman'),
('KTG003', 'Snack'),
('KTG004', 'Peralatan Rumah'),
('KTG005', 'Sembako');

-- Barang
INSERT INTO tb_barang VALUES
('BRG001', 'KTG001', 'Indomie Goreng', 'Pcs', 3500, 100),
('BRG002', 'KTG001', 'Indomie Kuah', 'Pcs', 3000, 80),
('BRG003', 'KTG002', 'Aqua 600ml', 'Botol', 4000, 200),
('BRG004', 'KTG002', 'Teh Botol Sosro', 'Botol', 5000, 150),
('BRG005', 'KTG003', 'Chitato 68g', 'Pcs', 12000, 50),
('BRG006', 'KTG003', 'Oreo 133g', 'Pcs', 10000, 60),
('BRG007', 'KTG005', 'Beras 5kg', 'Karung', 65000, 30),
('BRG008', 'KTG005', 'Gula Pasir 1kg', 'Kg', 18000, 40),
('BRG009', 'KTG005', 'Minyak Goreng 1L', 'Liter', 20000, 45),
('BRG010', 'KTG004', 'Sabun Cuci Piring', 'Pcs', 8000, 70);

-- Customer
INSERT INTO tb_customer VALUES
('CUS001', 'Budi Santoso', 'Jl. Merdeka No. 10', '081234567890'),
('CUS002', 'Siti Rahmawati', 'Jl. Sudirman No. 25', '082345678901'),
('CUS003', 'Ahmad Fauzi', 'Jl. Gatot Subroto No. 5', '083456789012'),
('CUS004', 'Dewi Lestari', 'Jl. Diponegoro No. 15', '084567890123'),
('CUS005', 'Umum', 'Toko Berkah Jaya', '-');
