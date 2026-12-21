package id.carment.app.model;

public class PelangganUser extends Pengguna {

    public PelangganUser() {
        super();
        setRole("customer");
    }

    public PelangganUser(int id, String nama, String email, String hp) {
        super(id, nama, email, hp, "customer");
    }

    @Override
    public String getLabelPeran() {
        return "Pelanggan";
    }
}
