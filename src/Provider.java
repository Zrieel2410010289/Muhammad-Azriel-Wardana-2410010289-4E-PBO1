public class Provider {
    // Atribut (private - Encapsulation)
    private String kodeProvider;
    private String namaProvider;
    private String jenisSinyal;

    // Constructor
    public Provider(String kodeProvider, String namaProvider, String jenisSinyal) {
        this.kodeProvider = kodeProvider;
        this.namaProvider = namaProvider;
        this.jenisSinyal = jenisSinyal;
    }

    // Accessor (Getter)
    public String getKodeProvider() { return kodeProvider; }
    public String getNamaProvider() { return namaProvider; }
    public String getJenisSinyal()  { return jenisSinyal; }

    // Mutator (Setter)
    public void setKodeProvider(String kodeProvider) { this.kodeProvider = kodeProvider; }
    public void setNamaProvider(String namaProvider) { this.namaProvider = namaProvider; }
    public void setJenisSinyal(String jenisSinyal)   { this.jenisSinyal = jenisSinyal; }

    @Override
    public String toString() {
        return "[" + kodeProvider + "] " + namaProvider + " (" + jenisSinyal + ")";
    }
}
