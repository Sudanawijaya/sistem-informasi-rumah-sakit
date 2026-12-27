-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 26 Bulan Mei 2025 pada 11.43
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `rumah_sakit`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `admin`
--

CREATE TABLE `admin` (
  `id_admin` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `admin`
--

INSERT INTO `admin` (`id_admin`, `username`, `password`) VALUES
(1, 'admin', 'admin123');

-- --------------------------------------------------------

--
-- Struktur dari tabel `dokter`
--

CREATE TABLE `dokter` (
  `id_dokter` varchar(10) NOT NULL,
  `nama_dokter` varchar(100) DEFAULT NULL,
  `telepon` varchar(15) DEFAULT NULL,
  `jenis_kelamin` enum('Laki-laki','Perempuan') DEFAULT NULL,
  `alamat` text DEFAULT NULL,
  `spesialis` varchar(100) DEFAULT NULL,
  `biaya` decimal(10,2) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `dokter`
--

INSERT INTO `dokter` (`id_dokter`, `nama_dokter`, `telepon`, `jenis_kelamin`, `alamat`, `spesialis`, `biaya`) VALUES
('DR-001', 'dr. Andi Wijaya', '081234567890', 'Laki-laki', 'Jl. Merpati No. 12, Denpasar', 'Umum', 150000.00),
('DR-002', 'dr. Siti Rahmawati', '085678901234', 'Perempuan', 'Jl. Kenanga No. 5, Gianyar', 'Anak', 200000.00),
('DR-003', 'dr. Budi Santoso', '082112345678', 'Laki-laki', 'Jl. Kamboja No. 9, Badung', 'Gigi', 175000.00),
('DR-004', 'dr. Maria Yuliana', '083812345678', 'Perempuan', 'Jl. Mawar No. 8, Tabanan', 'Kandungan', 225000.00),
('DR-005', 'dr. Dewa Made Aditya', '081322334455', 'Laki-laki', 'Jl. Anggrek No. 2, Singaraja', 'Saraf', 250000.00);

-- --------------------------------------------------------

--
-- Struktur dari tabel `obat`
--

CREATE TABLE `obat` (
  `kode_obat` varchar(10) NOT NULL,
  `nama_obat` varchar(100) DEFAULT NULL,
  `harga_obat` decimal(10,2) DEFAULT NULL,
  `dosis` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `obat`
--

INSERT INTO `obat` (`kode_obat`, `nama_obat`, `harga_obat`, `dosis`) VALUES
('OBT-001', 'Paracetamol', 15000.00, '500 mg'),
('OBT-002', 'Amoxicillin', 18000.00, '250 mg'),
('OBT-003', 'Ibuprofen', 20000.00, '400 mg'),
('OBT-004', 'Cefadroxil', 22000.00, '500 mg'),
('OBT-005', 'Ranitidine', 17000.00, '150 mg'),
('OBT-006', 'Metformin', 25000.00, '500 mg'),
('OBT-007', 'Omeprazole', 24000.00, '20 mg');

-- --------------------------------------------------------

--
-- Struktur dari tabel `pasien`
--

CREATE TABLE `pasien` (
  `id_pasien` varchar(10) NOT NULL,
  `nama_pasien` varchar(100) DEFAULT NULL,
  `umur` int(11) DEFAULT NULL,
  `jenis_kelamin` enum('Laki-laki','Perempuan') DEFAULT NULL,
  `alamat` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pasien`
--

INSERT INTO `pasien` (`id_pasien`, `nama_pasien`, `umur`, `jenis_kelamin`, `alamat`) VALUES
('PAS-001', 'Made Suryani', 28, 'Perempuan', 'Jl. Kamboja No. 10, Denpasar'),
('PAS-002', 'I Gede Putra', 35, 'Laki-laki', 'Jl. Anggrek No. 5, Gianyar'),
('PAS-003', 'Ni Komang Ayu', 22, 'Perempuan', 'Jl. Nusa Indah No. 8, Badung'),
('PAS-005', 'Ayu Lestari', 30, 'Perempuan', 'Jl. Dahlia No. 2, Singaraja'),
('PAS-006', 'Wayan Budiarta', 45, 'Laki-laki', 'Jl. Cempaka No. 4, Karangasem');

-- --------------------------------------------------------

--
-- Struktur dari tabel `pemeriksaan`
--

CREATE TABLE `pemeriksaan` (
  `id_pemeriksaan` varchar(10) NOT NULL,
  `id_dokter` varchar(10) DEFAULT NULL,
  `id_pasien` varchar(10) DEFAULT NULL,
  `diagnosa` text DEFAULT NULL,
  `tanggal_periksa` date DEFAULT NULL,
  `hasil` text DEFAULT NULL,
  `nama_dokter` varchar(100) DEFAULT NULL,
  `nama_pasien` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pemeriksaan`
--

INSERT INTO `pemeriksaan` (`id_pemeriksaan`, `id_dokter`, `id_pasien`, `diagnosa`, `tanggal_periksa`, `hasil`, `nama_dokter`, `nama_pasien`) VALUES
('PRS-001', 'DR-001', 'PAS-002', 'Berat', '2025-05-16', 'Rawat Inap', 'dr. Andi Wijaya', 'I Gede Putra'),
('PRS-002', 'DR-002', 'PAS-002', 'Ringan', '2025-05-16', 'Rawat Jalan', 'dr. Siti Rahmawati', 'I Gede Putra');

-- --------------------------------------------------------

--
-- Struktur dari tabel `perawat`
--

CREATE TABLE `perawat` (
  `id_perawat` varchar(10) NOT NULL,
  `nama_perawat` varchar(100) DEFAULT NULL,
  `umur` int(11) DEFAULT NULL,
  `jenis_kelamin` enum('Laki-laki','Perempuan') DEFAULT NULL,
  `alamat` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `perawat`
--

INSERT INTO `perawat` (`id_perawat`, `nama_perawat`, `umur`, `jenis_kelamin`, `alamat`) VALUES
('PRT-001', 'I Putu Adi Saputra', 28, 'Laki-laki', 'Jl. Raya Sesetan, Denpasar, Bali'),
('PRT-002', 'I Made Arta Wijaya', 29, 'Laki-laki', 'Jl. Raya Celuk, Gianyar, Bali'),
('PRT-003', 'Ni Putu Ayu Lestari', 26, 'Perempuan', 'Jl. By Pass Ngurah Rai, Sanur, Bali'),
('PRT-004', 'I Kadek Agus Pradnyana', 31, 'Laki-laki', 'Jl. Raya Mas, Ubud, Bali'),
('PRT-005', 'Ni Luh Desi Yuliani', 24, 'Perempuan', 'Jl. Gunung Agung, Denpasar, Bali'),
('PRT-006', 'I Gede Wira Mahendra', 30, 'Laki-laki', 'Jl. Danau Tamblingan, Sanur, Bali'),
('PRT-007', 'Ni Komang Sari Dewi', 27, 'Perempuan', 'Jl. Raya Andong, Ubud, Bali'),
('PRT-008', 'I Nyoman Jaya Saputra', 32, 'Laki-laki', 'Jl. Raya Kuta, Badung, Bali'),
('PRT-009', 'Ni Kadek Dwi Cahyani', 25, 'Perempuan', 'Jl. Tukad Yeh Aya, Denpasar, Bali');

-- --------------------------------------------------------

--
-- Struktur dari tabel `rawat_inap`
--

CREATE TABLE `rawat_inap` (
  `id_rawat_inap` varchar(10) NOT NULL,
  `id_pasien` varchar(10) DEFAULT NULL,
  `id_dokter` varchar(10) DEFAULT NULL,
  `biaya_dokter` decimal(10,2) DEFAULT NULL,
  `id_ruangan` varchar(10) DEFAULT NULL,
  `biaya_ruangan` decimal(10,2) DEFAULT NULL,
  `id_perawat` varchar(10) DEFAULT NULL,
  `tanggal_masuk` date DEFAULT NULL,
  `tanggal_keluar` date DEFAULT NULL,
  `lama_menginap` int(11) DEFAULT NULL,
  `total_biaya` double DEFAULT 0,
  `nama_dokter` varchar(100) DEFAULT NULL,
  `nama_pasien` varchar(100) DEFAULT NULL,
  `nama_perawat` varchar(100) DEFAULT NULL,
  `nama_ruangan` varchar(100) DEFAULT NULL,
  `spesialis` varchar(100) DEFAULT NULL,
  `jenis_pembayaran` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `rawat_inap`
--

INSERT INTO `rawat_inap` (`id_rawat_inap`, `id_pasien`, `id_dokter`, `biaya_dokter`, `id_ruangan`, `biaya_ruangan`, `id_perawat`, `tanggal_masuk`, `tanggal_keluar`, `lama_menginap`, `total_biaya`, `nama_dokter`, `nama_pasien`, `nama_perawat`, `nama_ruangan`, `spesialis`, `jenis_pembayaran`) VALUES
('RIN-001', 'PAS-002', 'DR-001', 150000.00, 'RGN-001', 1000000.00, 'PRT-001', '2025-05-16', '2025-05-30', 14, 1150000, 'dr. Andi Wijaya', 'I Gede Putra', 'I Putu Adi Saputra', 'Ruangan VIP A', 'Umum', 'Umum'),
('RIN-002', 'PAS-002', 'DR-001', 150000.00, 'RGN-001', 1000000.00, 'PRT-001', '2025-05-16', '2025-05-31', 15, 1150000, 'dr. Andi Wijaya', 'I Gede Putra', 'I Putu Adi Saputra', 'Ruangan VIP A', 'Umum', 'Umum');

-- --------------------------------------------------------

--
-- Struktur dari tabel `rawat_jalan`
--

CREATE TABLE `rawat_jalan` (
  `id_rawat_jalan` varchar(10) NOT NULL,
  `id_pasien` varchar(10) DEFAULT NULL,
  `id_dokter` varchar(10) DEFAULT NULL,
  `biaya_dokter` decimal(10,2) DEFAULT NULL,
  `kode_obat` varchar(10) DEFAULT NULL,
  `tanggal_periksa` date DEFAULT NULL,
  `nama_pasien` varchar(100) DEFAULT NULL,
  `nama_dokter` varchar(100) DEFAULT NULL,
  `nama_obat` varchar(100) DEFAULT NULL,
  `harga_obat` decimal(10,2) DEFAULT NULL,
  `total_biaya` decimal(10,2) DEFAULT NULL,
  `spesialis` varchar(100) DEFAULT NULL,
  `jenis_pembayaran` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `rawat_jalan`
--

INSERT INTO `rawat_jalan` (`id_rawat_jalan`, `id_pasien`, `id_dokter`, `biaya_dokter`, `kode_obat`, `tanggal_periksa`, `nama_pasien`, `nama_dokter`, `nama_obat`, `harga_obat`, `total_biaya`, `spesialis`, `jenis_pembayaran`) VALUES
('RJL-001', 'PAS-002', 'DR-002', 200000.00, 'OBT-005', '2025-05-16', 'I Gede Putra', 'dr. Siti Rahmawati', 'Ranitidine', 17000.00, 0.00, 'Anak', 'BPJS');

-- --------------------------------------------------------

--
-- Struktur dari tabel `ruangan`
--

CREATE TABLE `ruangan` (
  `id_ruangan` varchar(10) NOT NULL,
  `nama_ruangan` varchar(100) DEFAULT NULL,
  `biaya_ruangan` decimal(10,2) DEFAULT NULL,
  `tipe_ruangan` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `ruangan`
--

INSERT INTO `ruangan` (`id_ruangan`, `nama_ruangan`, `biaya_ruangan`, `tipe_ruangan`) VALUES
('RGN-001', 'Ruangan VIP A', 1000000.00, 'VIP'),
('RGN-002', 'Ruangan VIP B', 950000.00, 'VIP'),
('RGN-003', 'Ruangan Kelas 1 A', 700000.00, 'Kelas 1'),
('RGN-004', 'Ruangan Kelas 1 B', 650000.00, 'Kelas 1'),
('RGN-005', 'Ruangan Kelas 2 A', 400000.00, 'Kelas 2'),
('RGN-006', 'Ruangan Kelas 2 B', 350000.00, 'Kelas 2'),
('RGN-007', 'Ruangan Kelas 3 A', 150000.00, 'Kelas 3'),
('RGN-008', 'Ruangan Kelas 3 B', 100000.00, 'Kelas 3');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id_admin`);

--
-- Indeks untuk tabel `dokter`
--
ALTER TABLE `dokter`
  ADD PRIMARY KEY (`id_dokter`);

--
-- Indeks untuk tabel `obat`
--
ALTER TABLE `obat`
  ADD PRIMARY KEY (`kode_obat`);

--
-- Indeks untuk tabel `pasien`
--
ALTER TABLE `pasien`
  ADD PRIMARY KEY (`id_pasien`),
  ADD UNIQUE KEY `unique_id_pasien` (`id_pasien`);

--
-- Indeks untuk tabel `pemeriksaan`
--
ALTER TABLE `pemeriksaan`
  ADD PRIMARY KEY (`id_pemeriksaan`),
  ADD KEY `id_dokter` (`id_dokter`),
  ADD KEY `id_pasien` (`id_pasien`);

--
-- Indeks untuk tabel `perawat`
--
ALTER TABLE `perawat`
  ADD PRIMARY KEY (`id_perawat`);

--
-- Indeks untuk tabel `rawat_inap`
--
ALTER TABLE `rawat_inap`
  ADD PRIMARY KEY (`id_rawat_inap`),
  ADD KEY `id_pasien` (`id_pasien`),
  ADD KEY `id_dokter` (`id_dokter`),
  ADD KEY `id_ruangan` (`id_ruangan`),
  ADD KEY `id_perawat` (`id_perawat`);

--
-- Indeks untuk tabel `rawat_jalan`
--
ALTER TABLE `rawat_jalan`
  ADD PRIMARY KEY (`id_rawat_jalan`),
  ADD KEY `id_pasien` (`id_pasien`),
  ADD KEY `id_dokter` (`id_dokter`),
  ADD KEY `kode_obat` (`kode_obat`);

--
-- Indeks untuk tabel `ruangan`
--
ALTER TABLE `ruangan`
  ADD PRIMARY KEY (`id_ruangan`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `admin`
--
ALTER TABLE `admin`
  MODIFY `id_admin` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `pemeriksaan`
--
ALTER TABLE `pemeriksaan`
  ADD CONSTRAINT `pemeriksaan_ibfk_1` FOREIGN KEY (`id_dokter`) REFERENCES `dokter` (`id_dokter`),
  ADD CONSTRAINT `pemeriksaan_ibfk_2` FOREIGN KEY (`id_pasien`) REFERENCES `pasien` (`id_pasien`);

--
-- Ketidakleluasaan untuk tabel `rawat_inap`
--
ALTER TABLE `rawat_inap`
  ADD CONSTRAINT `rawat_inap_ibfk_1` FOREIGN KEY (`id_pasien`) REFERENCES `pasien` (`id_pasien`),
  ADD CONSTRAINT `rawat_inap_ibfk_2` FOREIGN KEY (`id_dokter`) REFERENCES `dokter` (`id_dokter`),
  ADD CONSTRAINT `rawat_inap_ibfk_3` FOREIGN KEY (`id_ruangan`) REFERENCES `ruangan` (`id_ruangan`),
  ADD CONSTRAINT `rawat_inap_ibfk_4` FOREIGN KEY (`id_perawat`) REFERENCES `perawat` (`id_perawat`);

--
-- Ketidakleluasaan untuk tabel `rawat_jalan`
--
ALTER TABLE `rawat_jalan`
  ADD CONSTRAINT `rawat_jalan_ibfk_1` FOREIGN KEY (`id_pasien`) REFERENCES `pasien` (`id_pasien`),
  ADD CONSTRAINT `rawat_jalan_ibfk_2` FOREIGN KEY (`id_dokter`) REFERENCES `dokter` (`id_dokter`),
  ADD CONSTRAINT `rawat_jalan_ibfk_3` FOREIGN KEY (`kode_obat`) REFERENCES `obat` (`kode_obat`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
