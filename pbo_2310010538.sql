-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 11 Nov 2025 pada 06.03
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pbo_2310010538`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `admin`
--

CREATE TABLE `admin` (
  `username` varchar(30) NOT NULL,
  `password` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `admin`
--

INSERT INTO `admin` (`username`, `password`) VALUES
('admin', '12345');

-- --------------------------------------------------------

--
-- Struktur dari tabel `datakedatangan`
--

CREATE TABLE `datakedatangan` (
  `NoSKKedatangan` varchar(15) NOT NULL,
  `Tgl` date DEFAULT NULL,
  `NIK` varchar(40) DEFAULT NULL,
  `AlamatAsal` varchar(35) DEFAULT NULL,
  `RT` varchar(4) DEFAULT NULL,
  `Kelurahan` varchar(25) DEFAULT NULL,
  `KodePos` varchar(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `datakedatangan`
--

INSERT INTO `datakedatangan` (`NoSKKedatangan`, `Tgl`, `NIK`, `AlamatAsal`, `RT`, `Kelurahan`, `KodePos`) VALUES
('SKK0001', '0013-05-17', '123', 'Rawasari', '12', 'Pelambuan', '234'),
('SKK0002', '0013-05-17', '2310010538', 'Handil', '71', 'Handil', '70221'),
('SKK0003', '0015-07-18', '123', 'Kapuas', '12', 'Kapuas', '7034'),
('SKK0004', '2025-11-07', '2310010538', 'Rawasari', '71', 'Pelambuan', '70221');

-- --------------------------------------------------------

--
-- Struktur dari tabel `datakelahiran`
--

CREATE TABLE `datakelahiran` (
  `NoSkKelahiran` varchar(15) NOT NULL,
  `Tgl` date DEFAULT NULL,
  `NmAnak` varchar(40) DEFAULT NULL,
  `TglLahir` date DEFAULT NULL,
  `TptLahir` varchar(35) DEFAULT NULL,
  `JK` varchar(15) DEFAULT NULL,
  `GolDar` varchar(2) DEFAULT NULL,
  `Agama` varchar(10) DEFAULT NULL,
  `AnakKe` varchar(2) DEFAULT NULL,
  `NikAyah` varchar(15) DEFAULT NULL,
  `NikIbu` varchar(15) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `datakelahiran`
--

INSERT INTO `datakelahiran` (`NoSkKelahiran`, `Tgl`, `NmAnak`, `TglLahir`, `TptLahir`, `JK`, `GolDar`, `Agama`, `AnakKe`, `NikAyah`, `NikIbu`) VALUES
('', '2025-11-01', 'tes', '2025-10-01', 'tes', 'Perempuan', 'o', 'tes', '1', '123', '124'),
('SKK-001', '2025-01-06', 'Tesss', '2025-01-01', 'Tesss', 'Perempuan', 'o', 'Tes', '1', '123', '124'),
('SKK-002', '2025-11-11', 'Tinie', '2005-08-20', 'handil', 'Laki laki', 'F', 'gk ada', '4', '12345', '123456');

-- --------------------------------------------------------

--
-- Struktur dari tabel `datakeluarga`
--

CREATE TABLE `datakeluarga` (
  `NoKK` varchar(15) NOT NULL,
  `TglTerbit` date DEFAULT NULL,
  `Alamat` varchar(35) DEFAULT NULL,
  `RT` varchar(4) DEFAULT NULL,
  `Kelurahan` varchar(40) DEFAULT NULL,
  `KodePos` varchar(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `datakematian`
--

CREATE TABLE `datakematian` (
  `NoSkKematian` varchar(15) NOT NULL,
  `tgl` date DEFAULT NULL COMMENT '%d-%m-%Y\r\n%d-%m-%Y\r\n%d-%m-%Y\r\n%d-%m-%Y\r\n%d-%m-%Y',
  `NIK` varchar(40) DEFAULT NULL,
  `TglMeninggal` date DEFAULT NULL COMMENT '%d-%m-%Y\r\n%d-%m-%Y\r\n%d-%m-%Y\r\n%d-%m-%Y\r\n%d-%m-%Y',
  `Penyebab` varchar(15) DEFAULT NULL,
  `RT` varchar(4) DEFAULT NULL,
  `Kelurahan` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Struktur dari tabel `datapenduduk`
--

CREATE TABLE `datapenduduk` (
  `NoKK` varchar(15) DEFAULT NULL,
  `NIK` varchar(15) NOT NULL,
  `Nama` varchar(40) DEFAULT NULL,
  `TanggalLahir` date DEFAULT NULL,
  `TempatLahir` varchar(100) DEFAULT NULL,
  `JenisKelamin` varchar(15) DEFAULT NULL,
  `GolonganDarah` varchar(2) DEFAULT NULL,
  `Agama` varchar(10) DEFAULT NULL,
  `Pendidikan` varchar(100) DEFAULT NULL,
  `Pekerjaan` varchar(100) DEFAULT NULL,
  `Status` varchar(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `datapenduduk`
--

INSERT INTO `datapenduduk` (`NoKK`, `NIK`, `Nama`, `TanggalLahir`, `TempatLahir`, `JenisKelamin`, `GolonganDarah`, `Agama`, `Pendidikan`, `Pekerjaan`, `Status`) VALUES
('124', '124', 'Annisa', '2025-11-11', 'Banjarmasin', 'Perempuan', 'o', 'tess', 'tess', 'tess', 'tess');

-- --------------------------------------------------------

--
-- Struktur dari tabel `datapindah`
--

CREATE TABLE `datapindah` (
  `NoSkPindah` varchar(15) NOT NULL,
  `Tgl` date DEFAULT NULL,
  `NIK` varchar(40) DEFAULT NULL,
  `AlamatBaru` varchar(35) DEFAULT NULL,
  `RT` varchar(4) DEFAULT NULL,
  `Kelurahan` varchar(25) DEFAULT NULL,
  `KodePos` varchar(6) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `datapindah`
--

INSERT INTO `datapindah` (`NoSkPindah`, `Tgl`, `NIK`, `AlamatBaru`, `RT`, `Kelurahan`, `KodePos`) VALUES
('SKP0001', '0017-08-17', '123', 'Sunda', '09', 'Sunda', '03');

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`username`);

--
-- Indeks untuk tabel `datakedatangan`
--
ALTER TABLE `datakedatangan`
  ADD PRIMARY KEY (`NoSKKedatangan`);

--
-- Indeks untuk tabel `datakelahiran`
--
ALTER TABLE `datakelahiran`
  ADD PRIMARY KEY (`NoSkKelahiran`);

--
-- Indeks untuk tabel `datakeluarga`
--
ALTER TABLE `datakeluarga`
  ADD PRIMARY KEY (`NoKK`);

--
-- Indeks untuk tabel `datakematian`
--
ALTER TABLE `datakematian`
  ADD PRIMARY KEY (`NoSkKematian`);

--
-- Indeks untuk tabel `datapenduduk`
--
ALTER TABLE `datapenduduk`
  ADD PRIMARY KEY (`NIK`);

--
-- Indeks untuk tabel `datapindah`
--
ALTER TABLE `datapindah`
  ADD PRIMARY KEY (`NoSkPindah`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
