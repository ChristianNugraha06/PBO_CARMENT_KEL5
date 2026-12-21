package id.carment.app.model;

public class StaffUser extends Pengguna {

    public StaffUser() {
        super();
        setRole("staff");
    }

    public StaffUser(int id, String nama, String email, String hp) {
        super(id, nama, email, hp, "staff");
    }

    @Override
    public String getLabelPeran() {
        return "Staff Operasional";
    }

    @Override
    public boolean bisaKelolaOperasional() {
        return true;
    }
}
