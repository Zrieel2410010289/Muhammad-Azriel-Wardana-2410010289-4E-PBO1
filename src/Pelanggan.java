public class Pelanggan {
    // Atribut (private - Encapsulation)
    private String idPelanggan;
    private String nama;
    private String noHp;

    // Constructor
    public Pelanggan(String idPelanggan, String nama, String noHp) {
        this.idPelanggan = idPelanggan;
        this.nama        = nama;
        this.noHp        = noHp;
    }

    // Accessor (Getter)
    public String getIdPelanggan() { return idPelanggan; }
    public String getNama()        { return nama; }
    public String getNoHp()        { return noHp; }

    // Mutator (Setter)
    public void setIdPelanggan(String idPelanggan) { this.idPelanggan = idPelanggan; }
    public void setNama(String nama)               { this.nama = nama; }
    public void setNoHp(String noHp)               { this.noHp = noHp; }

    @Override
    public String toString() {
        return "[" + idPelanggan + "] " + nama + " | No HP: " + noHp;
    }
}
