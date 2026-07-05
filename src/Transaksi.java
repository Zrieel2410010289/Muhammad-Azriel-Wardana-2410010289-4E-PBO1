public class Transaksi {
    // Atribut (private - Encapsulation)
    private String idTransaksi;
    private Pelanggan pelanggan;
    private Produk produk;
    private int jumlah;
    private String tanggal;
    private String status; // "Sukses", "Gagal", "Pending"

    // Constructor
    public Transaksi(String idTransaksi, Pelanggan pelanggan, Produk produk,
                     int jumlah, String tanggal) {
        this.idTransaksi = idTransaksi;
        this.pelanggan   = pelanggan;
        this.produk      = produk;
        this.jumlah      = jumlah;
        this.tanggal     = tanggal;
        this.status      = "Sukses";
    }

    // Accessor (Getter)
    public String getIdTransaksi()   { return idTransaksi; }
    public Pelanggan getPelanggan()  { return pelanggan; }
    public Produk getProduk()        { return produk; }
    public int getJumlah()           { return jumlah; }
    public String getTanggal()       { return tanggal; }
    public String getStatus()        { return status; }

    // Mutator (Setter)
    public void setIdTransaksi(String idTransaksi) { this.idTransaksi = idTransaksi; }
    public void setPelanggan(Pelanggan pelanggan)  { this.pelanggan = pelanggan; }
    public void setProduk(Produk produk)           { this.produk = produk; }
    public void setJumlah(int jumlah)              { this.jumlah = jumlah; }
    public void setTanggal(String tanggal)         { this.tanggal = tanggal; }
    public void setStatus(String status)           { this.status = status; }

    // Hitung total bayar
    public double getTotalBayar() {
        return produk.getHargaJual() * jumlah;
    }

    // Hitung total keuntungan
    public double getTotalKeuntungan() {
        return produk.hitungKeuntungan() * jumlah; // Polymorphism
    }

    public void tampilkanStruk() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("       STRUK TRANSAKSI PULSA & DATA        ");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("  ID Transaksi : " + idTransaksi);
        System.out.println("  Tanggal      : " + tanggal);
        System.out.println("  Pelanggan    : " + pelanggan.getNama());
        System.out.println("  No HP        : " + pelanggan.getNoHp());
        System.out.println("  Provider     : " + produk.getProvider().getNamaProvider());
        System.out.println("  Produk       : " + produk.getNamaProduk());
        System.out.println("  Jumlah       : " + jumlah);
        System.out.printf( "  Harga Satuan : Rp %.0f%n", produk.getHargaJual());
        System.out.printf( "  TOTAL BAYAR  : Rp %.0f%n", getTotalBayar());
        System.out.println("  Status       : " + status);
        System.out.println("╚══════════════════════════════════════════╝");
    }
}
