CARMENT Desktop (Staff & Walk-In) - Proyek Apache NetBeans (Maven)
==================================================================

1. Cara membuka & menjalankan di Apache NetBeans:
   - Buka NetBeans -> File -> Open Project -> pilih folder "carment-desktop-staff-v2".
   - Pastikan koneksi PostgreSQL aktif dan database "carment" sudah dibuat dengan
     menjalankan skrip SQL CARMENT (01_schema.sql, 02_data_awal.sql, dll.).
   - Sesuaikan kredensial database bila perlu melalui environment variable
     (CARMENT_DB_URL, CARMENT_DB_USER, CARMENT_DB_PASS), JVM property, atau
     src/main/resources/application.properties:
       DB_URL  (default: jdbc:postgresql://localhost:5432/carment)
       DB_USER (default: postgres)
       DB_PASS (default: postgres)
   - Jalankan kelas utama: id.carment.app.Main
   - Akun staf bawaan dari 02_data_awal.sql:
       Email    : staff@carment.id
       Password : password

2. Struktur Paket & Kaidah PBO:
   - id.carment.app                  : Main, PasswordHasher
   - id.carment.app.config           : DatabaseConfig
   - id.carment.app.model            : Pengguna (abstract), StaffUser, PelangganUser,
                                      Barang, Reservasi, Inspeksi, CarmentException,
                                      ValidasiException, TransaksiException
   - id.carment.app.repository       : BarangRepository, ReservasiRepository,
                                      UserRepository, InspeksiRepository (interface),
                                      JdbcBarangRepository, JdbcReservasiRepository,
                                      JdbcUserRepository, JdbcInspeksiRepository
   - id.carment.app.service          : LayananOperasionalStaff (abstract),
                                      LayananBarangService, LayananReservasiService
   - id.carment.app.ui               : LoginFrame, MainStaffFrame, DaftarBarangPanel,
                                      FormBarangDialog, ReservasiWalkInPanel,
                                      DaftarReservasiPanel, PengembalianDialog
