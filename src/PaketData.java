// Inheritance: PaketData mewarisi Produk
public class PaketData extends Produk {
    private String kuotaUtama;    // contoh: "10 GB"
    private int masaBerlaku;      // dalam hari
    private double bonusKuota;    // bonus kuota dalam GB

    // Constructor
    public PaketData(String kodeProduk, String namaProduk, Provider provider,
                     int stok, double hargaModal, double hargaJual,
                     String kuotaUtama, int masaBerlaku, double bonusKuota) {
        super(kodeProduk, namaProduk, provider, stok, hargaModal, hargaJual);
        this.kuotaUtama  = kuotaUtama;
        this.masaBerlaku = masaBerlaku;
        this.bonusKuota  = bonusKuota;
    }

    // Accessor (Getter)
    public String getKuotaUtama()  { return kuotaUtama; }
    public int getMasaBerlaku()    { return masaBerlaku; }
    public double getBonusKuota()  { return bonusKuota; }

    // Mutator (Setter)
    public void setKuotaUtama(String kuotaUtama)   { this.kuotaUtama = kuotaUtama; }
    public void setMasaBerlaku(int masaBerlaku)    { this.masaBerlaku = masaBerlaku; }
    public void setBonusKuota(double bonusKuota)   { this.bonusKuota = bonusKuota; }

    // Polymorphism: override hitungKeuntungan()
    // Paket data punya margin keuntungan 15% lebih tinggi dari harga modal
    @Override
    public double hitungKeuntungan() {
        double keuntunganDasar = hargaJual - hargaModal;
        double bonusMargin = hargaModal * 0.05; // bonus margin 5% untuk paket data
        return keuntunganDasar + bonusMargin;
    }

    // Override getInfoProduk() untuk tampilkan info kuota
    @Override
    public String getInfoProduk() {
        return String.format("[%s] %-25s | %s | Stok: %d | Harga: Rp %.0f | %s/%d hari",
            getKodeProduk(), getNamaProduk(), getProvider().getNamaProvider(),
            getStok(), getHargaJual(), kuotaUtama, masaBerlaku);
    }
}
