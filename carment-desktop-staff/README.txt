CARMENT Desktop (Staff & Walk-In) - Proyek Apache NetBeans (Maven + Matisse)
============================================================================

1. Cara membuka & menjalankan di Apache NetBeans:
   - Ekstrak ZIP ini, lalu di NetBeans: File -> Open Project -> pilih folder "carment-desktop-staff-v4".
   - Pastikan PostgreSQL aktif dan database "carment" sudah dibuat dengan skrip SQL CARMENT.
   - Sesuaikan kredensial database di src/main/resources/application.properties:
       db.url=jdbc:postgresql://localhost:5432/carment
       db.user=postgres
       db.password=postgres
   - Klik kanan proyek -> Clean and Build -> Run (kelas utama: id.carment.app.Main).
   - Akun staf bawaan dari 02_data_awal.sql:
       Email    : staff@carment.id
       Password : password

2. Semua file UI sekarang sudah dilengkapi file .form (Matisse GUI Builder):
   - LoginFrame.java + LoginFrame.form
   - MainStaffFrame.java + MainStaffFrame.form
   - DaftarBarangPanel.java + DaftarBarangPanel.form
   - FormBarangDialog.java + FormBarangDialog.form
   - ReservasiWalkInPanel.java + ReservasiWalkInPanel.form
   - DaftarReservasiPanel.java + DaftarReservasiPanel.form
   - PengembalianDialog.java + PengembalianDialog.form

   Buka salah satu file di atas di NetBeans untuk melihat tab Source dan Design.
