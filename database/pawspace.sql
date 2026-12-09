-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 08 Des 2026 pada 19.28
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
-- Database: `pawspace`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `adopsi`
--

CREATE TABLE `adopsi` (
  `id_adopsi` int(11) NOT NULL,
  `id_hewan` int(11) NOT NULL,
  `id_pengadopsi` int(11) NOT NULL,
  `tanggal_pengajuan` date NOT NULL,
  `status` enum('Menunggu','Disetujui','Ditolak') NOT NULL DEFAULT 'Menunggu',
  `catatan` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `adopsi`
--

INSERT INTO `adopsi` (`id_adopsi`, `id_hewan`, `id_pengadopsi`, `tanggal_pengajuan`, `status`, `catatan`) VALUES
(1, 1, 1, '2026-11-28', 'Menunggu', 'Tertarik mengadopsi Milo'),
(2, 2, 2, '2026-11-25', 'Disetujui', 'Pengajuan adopsi Luna diterima'),
(3, 3, 3, '2026-11-29', 'Menunggu', 'Tertarik mengadopsi Bruno');

-- --------------------------------------------------------

--
-- Struktur dari tabel `hewan`
--

CREATE TABLE `hewan` (
  `id_hewan` int(11) NOT NULL,
  `nama_hewan` varchar(100) NOT NULL,
  `jenis` varchar(50) NOT NULL,
  `ras` varchar(100) DEFAULT NULL,
  `umur` int(11) DEFAULT NULL,
  `jenis_kelamin` enum('Jantan','Betina') NOT NULL,
  `deskripsi` text DEFAULT NULL,
  `status` enum('Tersedia','Dalam Proses','Sudah Diadopsi') NOT NULL DEFAULT 'Tersedia',
  `foto_hewan` varchar(255) DEFAULT NULL,
  `id_kategori_hewan` int(11) DEFAULT NULL,
  `riwayat_kesehatan` text DEFAULT NULL,
  `catatan_khusus` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `hewan`
--

INSERT INTO `hewan` (`id_hewan`, `nama_hewan`, `jenis`, `ras`, `umur`, `jenis_kelamin`, `deskripsi`, `status`, `foto_hewan`, `id_kategori_hewan`, `riwayat_kesehatan`, `catatan_khusus`) VALUES
(1, 'Milo', 'Kucing', 'Persia', 2, 'Jantan', 'Kucing aktif dan ramah', 'Tersedia', 'assets/hewan/kucing/milo.jpg', 1, 'Belum memiliki catatan pemeriksaan kesehatan sebelumnya. Pemeriksaan kesehatan disarankan sebelum proses adopsi.', 'Aktif dan ramah. Membutuhkan perawatan bulu secara rutin.'),
(2, 'Luna', 'Kucing', 'Anggora', 1, 'Betina', 'Kucing tenang dan jinak', 'Sudah Diadopsi', 'assets/hewan/kucing/luna.jpg', 1, 'Belum tersedia catatan riwayat kesehatan dan vaksinasi.', 'Memiliki sifat tenang dan jinak. Perlu lingkungan yang nyaman dan tidak terlalu ramai.'),
(3, 'Bruno', 'Anjing', 'Golden Retriever', 3, 'Jantan', 'Anjing ramah dan suka bermain', 'Dalam Proses', 'assets/hewan/anjing/bruno.jpg', 2, 'Belum tersedia catatan pemeriksaan kesehatan sebelumnya.', 'Ramah dan suka bermain. Membutuhkan aktivitas fisik dan interaksi secara rutin.'),
(4, 'Mochi', 'Kelinci', 'Holland Lop', 1, 'Betina', 'Kelinci aktif dan mudah dirawat', 'Tersedia', 'assets/hewan/kelinci/mochi.jpg', 3, 'Belum ada', 'Membutuhkan kandang yang bersih serta lingkungan yang nyaman.'),
(5, 'Coco', 'Kucing', 'Persia', 2, 'Betina', 'Kucing manis dan aktif', 'Tersedia', 'assets/hewan/kucing/coco.jpg', 1, 'Pemeriksaan kesehatan umum telah dilakukan. Kondisi bulu dan nafsu makan dipantau', 'Perlu perawatan bulu secara rutin.'),
(6, 'Max', 'Anjing', 'Pomeranian', 1, 'Jantan', 'Anjing kecil dan bersahabat', 'Tersedia', 'assets/hewan/anjing/max.jpg', 2, 'Kondisi tubuh dan aktivitas dipantau.', 'Perlu perhatian pada kebersihan bulu dan lingkungan tempat tinggal.'),
(7, 'Oreo', 'Kelinci', 'Anggora', 1, 'Jantan', 'Kelinci jinak dan aktif', 'Tersedia', 'assets/hewan/kelinci/oreo.jpg', 3, 'Pola makan harus di pantau', 'Bulu perlu disisir secara rutin agar tidak mudah kusut.'),
(8, 'Snowy', 'Kucing', 'Kampung', 1, 'Betina', 'Kucing ramah dan mudah beradaptasi', 'Tersedia', 'assets/hewan/kucing/snowy.jpg', 1, 'Pemeriksaan kesehatan umum telah dilakukan sebelum ditawarkan untuk adopsi.', 'Perlu proses adaptasi secara bertahap di lingkungan baru.');

-- --------------------------------------------------------

--
-- Struktur dari tabel `kategori_hewan`
--

CREATE TABLE `kategori_hewan` (
  `id_kategori_hewan` int(11) NOT NULL,
  `nama_kategori` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `kategori_hewan`
--

INSERT INTO `kategori_hewan` (`id_kategori_hewan`, `nama_kategori`) VALUES
(1, 'Kucing'),
(2, 'Anjing'),
(3, 'Kelinci');

-- --------------------------------------------------------

--
-- Struktur dari tabel `kategori_produk`
--

CREATE TABLE `kategori_produk` (
  `id_kategori` int(11) NOT NULL,
  `nama_kategori` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `kategori_produk`
--

INSERT INTO `kategori_produk` (`id_kategori`, `nama_kategori`) VALUES
(1, 'Makanan Hewan'),
(2, 'Aksesoris'),
(3, 'Perawatan');

-- --------------------------------------------------------

--
-- Struktur dari tabel `pengadopsi`
--

CREATE TABLE `pengadopsi` (
  `id_pengadopsi` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `alamat` text NOT NULL,
  `no_telepon` varchar(20) NOT NULL,
  `email` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pengadopsi`
--

INSERT INTO `pengadopsi` (`id_pengadopsi`, `nama`, `alamat`, `no_telepon`, `email`) VALUES
(1, 'Andi Saputra', 'Palembang', '081234567890', 'andi@email.com'),
(2, 'Siti Amelia', 'Indralaya', '082345678901', 'siti@email.com'),
(3, 'Budi Pratama', 'Palembang', '083456789012', 'budi@email.com');

-- --------------------------------------------------------

--
-- Struktur dari tabel `produk`
--

CREATE TABLE `produk` (
  `id_produk` int(11) NOT NULL,
  `id_kategori` int(11) NOT NULL,
  `nama_produk` varchar(150) NOT NULL,
  `deskripsi` text DEFAULT NULL,
  `harga` decimal(12,2) NOT NULL,
  `stok` int(11) NOT NULL DEFAULT 0,
  `foto_produk` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `produk`
--

INSERT INTO `produk` (`id_produk`, `id_kategori`, `nama_produk`, `deskripsi`, `harga`, `stok`, `foto_produk`) VALUES
(1, 1, 'Whiskas Adult', 'Makanan kucing dewasa', 45000.00, 20, 'assets/produk/makanan/whiskas.jpg'),
(2, 1, 'Dog Food Premium', 'Makanan anjing berkualitas', 85000.00, 15, 'assets/produk/makanan/dogfood.jpg'),
(3, 2, 'Kalung Kucing', 'Kalung untuk kucing', 25000.00, 10, 'assets/produk/aksesoris/kalung.jpg'),
(4, 2, 'Tempat Makan Hewan', 'Tempat makan hewan plastik', 30000.00, 12, 'assets/produk/aksesoris/tempat-makan.jpg'),
(5, 3, 'Shampoo Hewan', 'Shampoo khusus hewan peliharaan', 40000.00, 8, 'assets/produk/perawatan/shampoo.jpg');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `adopsi`
--
ALTER TABLE `adopsi`
  ADD PRIMARY KEY (`id_adopsi`),
  ADD KEY `fk_adopsi_hewan` (`id_hewan`),
  ADD KEY `fk_adopsi_pengadopsi` (`id_pengadopsi`);

--
-- Indeks untuk tabel `hewan`
--
ALTER TABLE `hewan`
  ADD PRIMARY KEY (`id_hewan`),
  ADD KEY `fk_hewan_kategori` (`id_kategori_hewan`);

--
-- Indeks untuk tabel `kategori_hewan`
--
ALTER TABLE `kategori_hewan`
  ADD PRIMARY KEY (`id_kategori_hewan`);

--
-- Indeks untuk tabel `kategori_produk`
--
ALTER TABLE `kategori_produk`
  ADD PRIMARY KEY (`id_kategori`);

--
-- Indeks untuk tabel `pengadopsi`
--
ALTER TABLE `pengadopsi`
  ADD PRIMARY KEY (`id_pengadopsi`);

--
-- Indeks untuk tabel `produk`
--
ALTER TABLE `produk`
  ADD PRIMARY KEY (`id_produk`),
  ADD KEY `fk_produk_kategori` (`id_kategori`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `adopsi`
--
ALTER TABLE `adopsi`
  MODIFY `id_adopsi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT untuk tabel `hewan`
--
ALTER TABLE `hewan`
  MODIFY `id_hewan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- AUTO_INCREMENT untuk tabel `kategori_hewan`
--
ALTER TABLE `kategori_hewan`
  MODIFY `id_kategori_hewan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT untuk tabel `kategori_produk`
--
ALTER TABLE `kategori_produk`
  MODIFY `id_kategori` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT untuk tabel `pengadopsi`
--
ALTER TABLE `pengadopsi`
  MODIFY `id_pengadopsi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT untuk tabel `produk`
--
ALTER TABLE `produk`
  MODIFY `id_produk` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `adopsi`
--
ALTER TABLE `adopsi`
  ADD CONSTRAINT `fk_adopsi_hewan` FOREIGN KEY (`id_hewan`) REFERENCES `hewan` (`id_hewan`) ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_adopsi_pengadopsi` FOREIGN KEY (`id_pengadopsi`) REFERENCES `pengadopsi` (`id_pengadopsi`) ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `hewan`
--
ALTER TABLE `hewan`
  ADD CONSTRAINT `fk_hewan_kategori` FOREIGN KEY (`id_kategori_hewan`) REFERENCES `kategori_hewan` (`id_kategori_hewan`) ON UPDATE CASCADE;

--
-- Ketidakleluasaan untuk tabel `produk`
--
ALTER TABLE `produk`
  ADD CONSTRAINT `fk_produk_kategori` FOREIGN KEY (`id_kategori`) REFERENCES `kategori_produk` (`id_kategori`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
