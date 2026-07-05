public class Produk {
    // Atribut (private - Encapsulation)
    private String kodeProduk;
    private String namaProduk;
    private Provider provider;
    private int stok;
    protected double hargaModal;
    protected double hargaJual;

    // Constructor
    public Produk(String kodeProduk, String namaProduk, Provider provider,
                  int stok, double hargaModal, double hargaJual) {
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.provider   = provider;
        this.stok       = stok;
        this.hargaModal = hargaModal;
        this.hargaJual  = hargaJual;
    }

    // Accessor (Getter)
    public String getKodeProduk()  { return kodeProduk; }
    public String getNamaProduk()  { return namaProduk; }
    public Provider getProvider()  { return provider; }
    public int getStok()           { return stok; }
    public double getHargaModal()  { return hargaModal; }
    public double getHargaJual()   { return hargaJual; }

    // Mutator (Setter)
    public void setKodeProduk(String kodeProduk)   { this.kodeProduk = kodeProduk; }
    public void setNamaProduk(String namaProduk)   { this.namaProduk = namaProduk; }
    public void setProvider(Provider provider)     { this.provider = provider; }
    public void setStok(int stok)                  { this.stok = stok; }
    public void setHargaModal(double hargaModal)   { this.hargaModal = hargaModal; }
    public void setHargaJual(double hargaJual)     { this.hargaJual = hargaJual; }

    // Kurangi stok saat terjual
    public void kurangiStok(int jumlah) {
        this.stok -= jumlah;
    }

    // Hitung keuntungan per produk (bisa di-override)
    public double hitungKeuntungan() {
        return hargaJual - hargaModal;
    }

    public String getInfoProduk() {
        return String.format("[%s] %-25s | %s | Stok: %d | Harga: Rp %.0f",
            kodeProduk, namaProduk, provider.getNamaProvider(), stok, hargaJual);
    }

    @Override
    public String toString() {
        return getInfoProduk();
    }
}
