package id.carment.app.model;

public abstract class Pengguna {

    private int id;
    private String nama;
    private String email;
    private String hp;
    private String role;

    protected Pengguna() {
    }

    protected Pengguna(int id, String nama, String email, String hp, String role) {
        this.id = id;
        setNama(nama);
        setEmail(email);
        this.hp = hp;
        this.role = role;
    }

    public abstract String getLabelPeran();

    public boolean bisaKelolaOperasional() {
        return false;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public final void setNama(String nama) {
        this.nama = nama == null ? "" : nama.trim();
    }

    public String getEmail() {
        return email;
    }

    public final void setEmail(String email) {
        this.email = email == null ? "" : email.trim();
    }

    public String getHp() {
        return hp;
    }

    public void setHp(String hp) {
        this.hp = hp == null ? "" : hp.trim();
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
