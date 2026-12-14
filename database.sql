DROP DATABASE IF EXISTS perpustakaan;
CREATE DATABASE perpustakaan;
USE perpustakaan;

CREATE TABLE kategori (
    id_kategori   VARCHAR(6) PRIMARY KEY,
    nama_kategori VARCHAR(50) NOT NULL
);

CREATE TABLE buku (
    id_buku      VARCHAR(6) PRIMARY KEY,
    judul        VARCHAR(100) NOT NULL,
    penulis      VARCHAR(100),
    penerbit     VARCHAR(100),
    tahun_terbit INT,
    stok         INT NOT NULL DEFAULT 1,
    id_kategori  VARCHAR(6),
    FOREIGN KEY (id_kategori) REFERENCES kategori(id_kategori)
);

CREATE TABLE anggota (
    id_anggota     VARCHAR(6) PRIMARY KEY,
    nama           VARCHAR(100) NOT NULL,
    alamat         VARCHAR(150),
    no_hp          VARCHAR(15),
    tanggal_daftar DATE
);

CREATE TABLE petugas (
    id_petugas VARCHAR(6) PRIMARY KEY,
    nama       VARCHAR(100) NOT NULL,
    jabatan    VARCHAR(50)
);

CREATE TABLE peminjaman (
    id_peminjaman   VARCHAR(6) PRIMARY KEY,
    id_anggota      VARCHAR(6) NOT NULL,
    id_buku         VARCHAR(6) NOT NULL,
    id_petugas      VARCHAR(6) NOT NULL,
    tanggal_pinjam  DATE NOT NULL,
    tanggal_kembali DATE,
    status          ENUM('dipinjam','kembali') NOT NULL DEFAULT 'dipinjam',
    FOREIGN KEY (id_anggota) REFERENCES anggota(id_anggota),
    FOREIGN KEY (id_buku)    REFERENCES buku(id_buku),
    FOREIGN KEY (id_petugas) REFERENCES petugas(id_petugas)
);

INSERT INTO kategori VALUES
('K001','Novel'), ('K002','Teknologi'), ('K003','Sejarah'), ('K004','Sains'), ('K005','Pengembangan Diri');

INSERT INTO buku VALUES
('B001','Laskar Pelangi','Andrea Hirata','Bentang Pustaka',2005,5,'K001'),
('B002','Bumi Manusia','Pramoedya Ananta Toer','Hasta Mitra',1980,3,'K001'),
('B003','Dilan 1990','Pidi Baiq','Pastel Books',2014,4,'K001'),
('B004','Negeri 5 Menara','Ahmad Fuadi','Gramedia',2009,4,'K001'),
('B005','Bumi','Tere Liye','Gramedia',2014,6,'K001'),
('B006','Clean Code','Robert C. Martin','Prentice Hall',2008,2,'K002'),
('B007','Head First Java','Kathy Sierra','O''Reilly',2005,3,'K002'),
('B008','Sapiens','Yuval Noah Harari','KPG',2017,3,'K003'),
('B009','Kosmos','Carl Sagan','KPG',2016,2,'K004'),
('B010','Filosofi Teras','Henry Manampiring','Kompas',2018,5,'K005');

INSERT INTO anggota VALUES
('A001','Andi Saputra','Mataram','081200000001','2026-01-10'),
('A002','Budi Santoso','Lombok Barat','081200000002','2026-02-15'),
('A003','Citra Lestari','Mataram','081200000003','2026-03-20'),
('A004','Dewi Anggraini','Lombok Tengah','081200000004','2026-04-05'),
('A005','Eka Pratama','Mataram','081200000005','2026-05-12'),
('A006','Fitri Handayani','Lombok Timur','081200000006','2026-06-18'),
('A007','Gilang Ramadhan','Mataram','081200000007','2026-07-22'),
('A008','Hana Puspita','Lombok Utara','081200000008','2026-08-30');

INSERT INTO petugas VALUES
('P001','Rina Wati','Kepala Perpustakaan'), ('P002','Doni Kurniawan','Pustakawan'), ('P003','Sari Utami','Admin');

INSERT INTO peminjaman VALUES
('PJ001','A001','B001','P002','2026-11-02','2026-11-09','kembali'),
('PJ002','A002','B006','P002','2026-11-05','2026-11-12','kembali'),
('PJ003','A003','B010','P003','2026-11-10','2026-11-17','kembali'),
('PJ004','A004','B002','P002','2026-11-18','2026-11-25','kembali'),
('PJ005','A005','B007','P003','2026-11-25','2026-12-02','kembali'),
('PJ006','A006','B005','P002','2026-12-01',NULL,'dipinjam'),
('PJ007','A007','B008','P003','2026-12-07',NULL,'dipinjam'),
('PJ008','A008','B009','P002','2026-12-11',NULL,'dipinjam');
