# CARMENT Desktop (Staff & Walk-In)

Aplikasi *desktop* berbasis **Java Swing (NetBeans Matisse)** dan **PostgreSQL** untuk mendukung operasional staf rental kamera & perlengkapan **CARMENT**. Proyek ini dirancang dengan menerapkan kaidah **Pemrograman Berorientasi Objek (PBO)**, prinsip **SOLID**, serta arsitektur berlapis (*layered architecture*) agar mudah dikembangkan secara kolaboratif oleh tim.

---

## 📋 Daftar Isi

1. [Fitur Utama](#-fitur-utama)
2. [Prasyarat Sistem](#-prasyarat-sistem)
3. [Struktur Proyek & Arsitektur](#-struktur-proyek--arsitektur)
4. [Penerapan PBO & Prinsip SOLID](#-penerapan-pbo--prinsip-solid)
5. [Cara Membuka & Menjalankan di NetBeans](#-cara-membuka--menjalankan-di-netbeans)
6. [Konfigurasi Database PostgreSQL](#-konfigurasi-database-postgresql)
7. [Kredensial Akun Bawaan](#-kredensial-akun-bawaan)
8. [Panduan Pembagian Tugas & Git](#-panduan-pembagian-tugas--git)
9. [Troubleshooting Umum](#-troubleshooting-umum)

---

## ✨ Fitur Utama

1. **Autentikasi Staff (`LoginFrame`)**
   * Login khusus peran `staff` dan `owner`.
   * Mendukung verifikasi sandi `BCrypt` (kompatibel dengan hash `$2a$`, `$2b$`, dan `$2y$` dari PHP), `sha256:`, serta *fallback* teks biasa untuk pengujian lokal.
2. **Manajemen Inventaris Barang (`DaftarBarangPanel` & `FormBarangDialog`)**
   * Menampilkan daftar barang beserta kategori, harga sewa, dan status.
   * Filter berdasarkan kategori barang.
   * Tambah dan edit data barang (nama, kategori, harga/hari, deposit, spesifikasi, kondisi, dan status `Available` / `Maintenance`).
3. **Reservasi Walk-In (`ReservasiWalkInPanel`)**
   * Pembuatan akun pelanggan *walk-in* otomatis berdasarkan nomor HP jika belum terdaftar.
   * Pilihan unit barang yang hanya berstatus `Available`.
   * Validasi bentrok jadwal tanggal (*date conflict check*) di PostgreSQL menggunakan `daterange`.
   * Perhitungan estimasi biaya sewa dan deposit secara *real-time*.
4. **Daftar Reservasi & Pengembalian (`DaftarReservasiPanel` & `PengembalianDialog`)**
   * Memantau daftar reservasi aktif.
   * Proses pengembalian unit dan pencatatan inspeksi kondisi (`Baik`, `Kurang Baik`, `Rusak`).
   * Pembuatan tiket *maintenance* otomatis jika unit dikembalikan dalam kondisi `Rusak`, serta pembaruan status unit (`Available` / `Maintenance`).

---

## 🛠️ Prasyarat Sistem

* **JDK 21** (sesuai konfigurasi `pom.xml`)
* **Apache NetBeans** (disarankan versi 20 ke atas agar dukungan Maven & Matisse optimal)
* **PostgreSQL** (disarankan versi 14+)
* Koneksi internet saat pertama kali membuka proyek agar Maven dapat mengunduh dependensi:
  * `org.postgresql:postgresql:42.7.5`
  * `org.mindrot:jbcrypt:0.4`

---

## 📁 Struktur Proyek & Arsitektur

Seluruh kode sumber berada di bawah paket utama **`id.carment.app`**:

```text
carment-desktop-staff-v4/
├── nbproject/
│   └── project.xml                  # Metadata proyek Maven NetBeans
├── src/
│   └── main/
│       ├── java/id/carment/app/
│       │   ├── Main.java            # Entry point & Composition Root (DI)
│       │   ├── PasswordHasher.java  # Utilitas hash & verifikasi BCrypt/SHA-256
│       │   ├── config/
│       │   │   └── DatabaseConfig.java
│       │   ├── model/               # Entitas domain & kustom exception
│       │   │   ├── Barang.java
│       │   │   ├── Inspeksi.java
│       │   │   ├── PelangganUser.java
│       │   │   ├── Pengguna.java (abstract)
│       │   │   ├── Reservasi.java
│       │   │   ├── StaffUser.java
│       │   │   ├── CarmentException.java
│       │   │   ├── TransaksiException.java
│       │   │   └── ValidasiException.java
│       │   ├── repository/          # Interface DAO & implementasi JDBC
│       │   │   ├── BarangRepository.java
│       │   │   ├── InspeksiRepository.java
│       │   │   ├── ReservasiRepository.java
│       │   │   ├── UserRepository.java
│       │   │   ├── JdbcBarangRepository.java
│       │   │   ├── JdbcInspeksiRepository.java
│       │   │   ├── JdbcReservasiRepository.java
│       │   │   └── JdbcUserRepository.java
│       │   ├── service/             # Logika bisnis & manajemen transaksi
│       │   │   ├── LayananOperasionalStaff.java (abstract)
│       │   │   ├── LayananBarangService.java
│       │   │   └── LayananReservasiService.java
│       │   └── ui/                  # Form GUI Swing (Matisse .java + .form)
│       │       ├── DaftarBarangPanel.java & .form
│       │       ├── DaftarReservasiPanel.java & .form
│       │       ├── FormBarangDialog.java & .form
│       │       ├── LoginFrame.java & .form
│       │       ├── MainStaffFrame.java & .form
│       │       ├── PengembalianDialog.java & .form
│       │       └── ReservasiWalkInPanel.java & .form
│       └── resources/
│           └── application.properties
├── .gitignore
├── pom.xml
└── README.md
```

---

## 🧩 Penerapan PBO & Prinsip SOLID

* **Encapsulation & Abstraction:** Seluruh atribut model bersifat `private` dengan getter/setter tervalidasi. `Pengguna` dan `LayananOperasionalStaff` dirancang sebagai *abstract class*.
* **Inheritance & Polymorphism:** `StaffUser` dan `PelangganUser` mewarisi `Pengguna` serta meng-*override* `getLabelPeran()` dan `bisaKelolaOperasional()`. Hierarki exception `ValidasiException` dan `TransaksiException` mewarisi `CarmentException`.
* **Single Responsibility Principle (SRP):** Tanggung jawab dipisah jelas ke lapisan `config`, `model`, `repository`, `service`, dan `ui`.
* **Open/Closed Principle (OCP):** Penambahan peran baru atau implementasi repository selain PostgreSQL dapat dilakukan tanpa mengubah logika inti di `service` dan `ui`.
* **Liskov Substitution Principle (LSP):** Layanan dan antarmuka pengguna bergantung pada tipe induk `Pengguna`, sehingga subclass dapat saling menggantikan dengan aman.
* **Interface Segregation Principle (ISP):** Kontrak repository dipecah spesifik (`UserRepository`, `BarangRepository`, `ReservasiRepository`, `InspeksiRepository`).
* **Dependency Inversion Principle (DIP):** Seluruh *service* bergantung pada *interface* repository dan `DatabaseConfig` yang disuntikkan melalui konstruktor dari `Main.java` (*composition root*).

---

## 🚀 Cara Membuka & Menjalankan di NetBeans

1. Ekstrak arsip `carment-desktop-staff-v4.zip`.
2. Buka **Apache NetBeans** → **File** → **Open Project...** (atau `Ctrl + Shift + O`).
3. Pilih folder `carment-desktop-staff-v4` (folder yang berisi `pom.xml`), lalu klik **Open Project**.
4. Tunggu beberapa saat hingga Maven selesai mengunduh dependensi.
5. Sesuaikan konfigurasi database di `src/main/resources/application.properties`.
6. Klik kanan proyek **carment-desktop-staff** → **Clean and Build**.
7. Klik kanan proyek → **Run** (kelas utama: `id.carment.app.Main`).

> **Catatan Matisse GUI Builder:** Seluruh file di paket `id.carment.app.ui` dilengkapi file pendamping `.form`, sehingga tab **Source** dan **Design** dapat dibuka langsung di NetBeans.

---

## 🗄️ Konfigurasi Database PostgreSQL

Aplikasi membaca kredensial database dengan urutan prioritas berikut (diatur oleh `DatabaseConfig.java`):

1. **Environment Variable:** `CARMENT_DB_URL`, `CARMENT_DB_USER`, `CARMENT_DB_PASS`
2. **JVM System Property:** `-Ddb.url=...`, `-Ddb.user=...`, `-Ddb.password=...`
3. **File Properti:** `src/main/resources/application.properties`
4. **Nilai Default:**

   ```properties
   db.url=jdbc:postgresql://localhost:5432/carment
   db.user=postgres
   db.password=postgres
   ```

Pastikan database **`carment`** sudah dibuat di PostgreSQL dan memiliki tabel yang dibutuhkan oleh repository:

* `users`
* `kategori`
* `barang`
* `reservasi`
* `inspeksi`
* `maintenance`

---

## 🔑 Kredensial Akun Bawaan

Akun staf bawaan dari data awal proyek CARMENT (`02_data_awal.sql`):

* **Email:** `staff@carment.id`
* **Password:** `password`

---

## 👥 Panduan Pembagian Tugas & Git

Agar proses *merge* antar anggota kelompok tetap rapi dan minim konflik:

* **Modul Login & Fondasi:** `pom.xml`, `Main.java`, `PasswordHasher.java`, `DatabaseConfig.java`, `Pengguna`, `StaffUser`, `PelangganUser`, `CarmentException`, `TransaksiException`, `UserRepository`, `JdbcUserRepository`, `LoginFrame` (`.java` + `.form`).
* **Modul Barang:** `Barang`, `BarangRepository`, `JdbcBarangRepository`, `LayananBarangService`, `DaftarBarangPanel` (`.java` + `.form`), `FormBarangDialog` (`.java` + `.form`).
* **Modul Reservasi Walk-In & Pengembalian:** `Reservasi`, `Inspeksi`, `ValidasiException`, `ReservasiRepository`, `JdbcReservasiRepository`, `InspeksiRepository`, `JdbcInspeksiRepository`, `LayananOperasionalStaff`, `LayananReservasiService`, `ReservasiWalkInPanel` (`.java` + `.form`), `DaftarReservasiPanel` (`.java` + `.form`), `PengembalianDialog` (`.java` + `.form`).

> **Tips:** Jangan ikut men-commit folder `target/` maupun kredensial PostgreSQL pribadi di `application.properties`.

---

## 🛠️ Troubleshooting Umum

* **`FATAL: password authentication failed for user ...`** Periksa kembali nilai `db.user` dan `db.password` di `src/main/resources/application.properties` dan pastikan sesuai dengan akun PostgreSQL lokal.
* **`FATAL: database "carment" does not exist`** Buat database `carment` terlebih dahulu di PostgreSQL (melalui pgAdmin, DBeaver, atau `psql`) lalu jalankan skrip SQL skema dan data awal CARMENT.
* **Tab `Design` tidak muncul di NetBeans** Pastikan file `.java` dan `.form` memiliki nama yang sama persis dan berada di dalam folder `src/main/java/id/carment/app/ui/`.
* **Error `release version 21 not supported`** Pastikan *Java Platform* proyek di NetBeans sudah mengarah ke **JDK 21** (**Project Properties** → **Build** → **Compile** → **Java Platform**).