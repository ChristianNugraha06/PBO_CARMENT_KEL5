package id.carment.app.service;

import id.carment.app.model.Pengguna;
import id.carment.app.model.ValidasiException;

public abstract class LayananOperasionalStaff {

    protected void pastikanAksesStaff(Pengguna pengguna) throws ValidasiException {
        if (pengguna == null || !pengguna.bisaKelolaOperasional()) {
            throw new ValidasiException("Akses ditolak: hanya akun staff yang diizinkan melakukan aksi ini.");
        }
    }
}
