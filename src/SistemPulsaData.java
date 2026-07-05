import java.util.Scanner;

public class SistemPulsaData {

    // Array untuk menyimpan data
    static Transaksi[] daftarTransaksi   = new Transaksi[200];
    static Pelanggan[] daftarPelanggan   = new Pelanggan[100];
    static int jumlahTransaksi = 0;
    static int jumlahPelanggan = 0;

    // Array Provider
    static Provider[] daftarProvider = {
        new Provider("TLS", "Telkomsel",  "4G/5G"),
        new Provider("IND", "Indosat",    "4G/5G"),
        new Provider("XL",  "XL Axiata",  "4G"),
        new Provider("TRI", "Tri",        "4G"),
        new Provider("SMF", "Smartfren",  "4G")
    };

    // Array Produk — campuran Pulsa (Produk) dan Paket Data (PaketData)
    static Produk[] daftarProduk = {
        // Pulsa Telkomsel
        new Produk("TLS-P5",  "Pulsa Telkomsel 5rb",  daftarProvider[0], 100,  4500,  5500),
        new Produk("TLS-P10", "Pulsa Telkomsel 10rb", daftarProvider[0], 100,  9500, 10500),
        new Produk("TLS-P25", "Pulsa Telkomsel 25rb", daftarProvider[0],  80, 24000, 25500),
        new Produk("TLS-P50", "Pulsa Telkomsel 50rb", daftarProvider[0],  50, 48500, 51000),
        // Pulsa Indosat
        new Produk("IND-P5",  "Pulsa Indosat 5rb",    daftarProvider[1], 100,  4500,  5500),
        new Produk("IND-P10", "Pulsa Indosat 10rb",   daftarProvider[1], 100,  9500, 10500),
        new Produk("IND-P25", "Pulsa Indosat 25rb",   daftarProvider[1],  80, 24000, 25500),
        // Pulsa XL
        new Produk("XL-P10",  "Pulsa XL 10rb",        daftarProvider[2], 100,  9500, 10500),
        new Produk("XL-P25",  "Pulsa XL 25rb",        daftarProvider[2],  80, 24000, 25500),
        // Paket Data Telkomsel
        new PaketData("TLS-D1",  "Paket Data TLS 1GB",   daftarProvider[0], 50,  9000, 12000, "1 GB",   7,  0),
        new PaketData("TLS-D5",  "Paket Data TLS 5GB",   daftarProvider[0], 50, 30000, 35000, "5 GB",  30,  1),
        new PaketData("TLS-D15", "Paket Data TLS 15GB",  daftarProvider[0], 30, 55000, 65000, "15 GB", 30,  3),
        // Paket Data Indosat
        new PaketData("IND-D3",  "Paket Data IND 3GB",   daftarProvider[1], 50, 15000, 19000, "3 GB",  30,  0),
        new PaketData("IND-D10", "Paket Data IND 10GB",  daftarProvider[1], 40, 35000, 42000, "10 GB", 30,  2),
        // Paket Data XL
        new PaketData("XL-D8",   "Paket Data XL 8GB",    daftarProvider[2], 40, 28000, 34000, "8 GB",  30,  1),
    };

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║   SISTEM PENJUALAN PULSA & PAKET DATA    ║");
        System.out.println("║   CepetIsi - Banjarmasin                 ║");
        System.out.println("╚══════════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            tampilkanMenu();
            try {
                int pilihan = Integer.parseInt(scanner.nextLine().trim());
                // Seleksi switch
                switch (pilihan) {
                    case 1: lihatSemuaProduk();        break;
                    case 2: lihatProdukByProvider();   break;
                    case 3: beliPulsa();               break;
                    case 4: beliPaketData();           break;
                    case 5: cekStok();                 break;
                    case 6: riwayatTransaksi();        break;
                    case 7: laporan();                 break;
                    case 0:
                        System.out.println("\nTerima kasih sudah menggunakan CepetIsi!");
                        System.out.println("Salam sukses! 📱");
                        running = false;
                        break;
                    default:
                        System.out.println("⚠ Pilihan tidak valid! Masukkan angka 0-7.");
                }
            } catch (NumberFormatException e) {
                System.out.println("⚠ Input tidak valid! Harap masukkan angka.");
            }
        }
        scanner.close();
    }

    static void tampilkanMenu() {
        System.out.println("\n┌──────────────────────────────────────┐");
        System.out.println("│             MENU UTAMA               │");
        System.out.println("├──────────────────────────────────────┤");
        System.out.println("│ 1. Lihat Semua Produk                │");
        System.out.println("│ 2. Lihat Produk per Provider         │");
        System.out.println("│ 3. Beli Pulsa                        │");
        System.out.println("│ 4. Beli Paket Data                   │");
        System.out.println("│ 5. Cek Stok Produk                   │");
        System.out.println("│ 6. Riwayat Transaksi                 │");
        System.out.println("│ 7. Laporan Penjualan & Keuntungan    │");
        System.out.println("│ 0. Keluar                            │");
        System.out.println("└──────────────────────────────────────┘");
        System.out.print("Pilihan Anda: ");
    }

    static void lihatSemuaProduk() {
        System.out.println("\n═══ SEMUA PRODUK TERSEDIA ═══");
        System.out.println("\n── PULSA ──");
        int no = 1;
        // Perulangan tampil pulsa
        for (int i = 0; i < daftarProduk.length; i++) {
            if (!(daftarProduk[i] instanceof PaketData)) {
                System.out.println(no++ + ". " + daftarProduk[i].getInfoProduk());
            }
        }
        System.out.println("\n── PAKET DATA ──");
        // Perulangan tampil paket data
        for (int i = 0; i < daftarProduk.length; i++) {
            if (daftarProduk[i] instanceof PaketData) {
                System.out.println(no++ + ". " + daftarProduk[i].getInfoProduk());
            }
        }
    }

    static void lihatProdukByProvider() {
        System.out.println("\n═══ LIHAT PRODUK PER PROVIDER ═══");
        // Perulangan tampil provider
        for (int i = 0; i < daftarProvider.length; i++) {
            System.out.println((i + 1) + ". " + daftarProvider[i]);
        }
        try {
            System.out.print("Pilih Provider (1-" + daftarProvider.length + "): ");
            int p = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (p < 0 || p >= daftarProvider.length)
                throw new IllegalArgumentException("Pilihan provider tidak valid!");

            String kodeTarget = daftarProvider[p].getKodeProvider();
            System.out.println("\n── Produk " + daftarProvider[p].getNamaProvider() + " ──");

            boolean ada = false;
            // Perulangan filter produk by provider
            for (int i = 0; i < daftarProduk.length; i++) {
                if (daftarProduk[i].getProvider().getKodeProvider().equals(kodeTarget)) {
                    System.out.println((i + 1) + ". " + daftarProduk[i].getInfoProduk());
                    ada = true;
                }
            }
            // Seleksi
            if (!ada) System.out.println("Belum ada produk untuk provider ini.");

        } catch (NumberFormatException e) {
            System.out.println("⚠ Input tidak valid!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }
    }

    static void beliPulsa() {
        System.out.println("\n═══ BELI PULSA ═══");
        try {
            // Tampil pulsa saja
            System.out.println("Daftar Pulsa Tersedia:");
            int[] indexPulsa = new int[daftarProduk.length];
            int count = 0;
            for (int i = 0; i < daftarProduk.length; i++) {
                if (!(daftarProduk[i] instanceof PaketData)) {
                    System.out.println((count + 1) + ". " + daftarProduk[i].getInfoProduk());
                    indexPulsa[count++] = i;
                }
            }

            System.out.print("Pilih Produk (1-" + count + "): ");
            int pil = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (pil < 0 || pil >= count)
                throw new IllegalArgumentException("Pilihan produk tidak valid!");

            prosesBeli(daftarProduk[indexPulsa[pil]]);

        } catch (NumberFormatException e) {
            System.out.println("⚠ Input tidak valid!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }
    }

    static void beliPaketData() {
        System.out.println("\n═══ BELI PAKET DATA ═══");
        try {
            // Tampil paket data saja
            System.out.println("Daftar Paket Data Tersedia:");
            int[] indexData = new int[daftarProduk.length];
            int count = 0;
            for (int i = 0; i < daftarProduk.length; i++) {
                if (daftarProduk[i] instanceof PaketData) {
                    System.out.println((count + 1) + ". " + daftarProduk[i].getInfoProduk());
                    indexData[count++] = i;
                }
            }

            System.out.print("Pilih Produk (1-" + count + "): ");
            int pil = Integer.parseInt(scanner.nextLine().trim()) - 1;
            if (pil < 0 || pil >= count)
                throw new IllegalArgumentException("Pilihan produk tidak valid!");

            prosesBeli(daftarProduk[indexData[pil]]);

        } catch (NumberFormatException e) {
            System.out.println("⚠ Input tidak valid!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠ Error: " + e.getMessage());
        }
    }

    // Method pembantu proses beli — dipakai oleh beliPulsa dan beliPaketData
    static void prosesBeli(Produk produk) {
        try {
            // Cek stok dulu
            if (produk.getStok() <= 0)
                throw new IllegalArgumentException("Stok produk habis!");

            // IO: input data pelanggan
            System.out.print("Nama Pembeli   : ");
            String nama = scanner.nextLine().trim();
            if (nama.isEmpty()) throw new IllegalArgumentException("Nama tidak boleh kosong!");

            System.out.print("Nomor HP Tujuan: ");
            String noHp = scanner.nextLine().trim();
            if (noHp.isEmpty()) throw new IllegalArgumentException("Nomor HP tidak boleh kosong!");
            if (noHp.length() < 10 || noHp.length() > 13)
                throw new IllegalArgumentException("Nomor HP tidak valid! (10-13 digit)");

            System.out.print("Jumlah         : ");
            int jumlah = Integer.parseInt(scanner.nextLine().trim());
            if (jumlah <= 0) throw new IllegalArgumentException("Jumlah harus lebih dari 0!");
            if (jumlah > produk.getStok())
                throw new IllegalArgumentException("Stok tidak mencukupi! Stok tersedia: " + produk.getStok());

            System.out.print("Tanggal (dd/mm/yyyy): ");
            String tanggal = scanner.nextLine().trim();
            if (tanggal.isEmpty()) throw new IllegalArgumentException("Tanggal tidak boleh kosong!");

            // Buat object Pelanggan dan Transaksi
            String idP = "PLG" + String.format("%03d", jumlahPelanggan + 1);
            Pelanggan pelanggan = new Pelanggan(idP, nama, noHp);
            daftarPelanggan[jumlahPelanggan++] = pelanggan;

            String idT = "TRX" + String.format("%03d", jumlahTransaksi + 1);
            Transaksi trx = new Transaksi(idT, pelanggan, produk, jumlah, tanggal);
            daftarTransaksi[jumlahTransaksi++] = trx;

            // Kurangi stok
            produk.kurangiStok(jumlah);

            System.out.println("\n✅ Transaksi berhasil!");
            trx.tampilkanStruk();

        } catch (NumberFormatException e) {
            System.out.println("⚠ Input angka tidak valid!");
        } catch (IllegalArgumentException e) {
            System.out.println("⚠ Error: " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("⚠ Error: Kapasitas data penuh!");
        }
    }

    static void cekStok() {
        System.out.println("\n═══ CEK STOK PRODUK ═══");
        System.out.printf("%-12s %-28s %-15s %-6s%n", "Kode", "Nama Produk", "Provider", "Stok");
        System.out.println("─".repeat(65));
        // Perulangan tampil stok
        for (int i = 0; i < daftarProduk.length; i++) {
            String statusStok = daftarProduk[i].getStok() == 0 ? " ⚠ HABIS" :
                                daftarProduk[i].getStok() < 10 ? " ⚠ HAMPIR HABIS" : "";
            System.out.printf("%-12s %-28s %-15s %-6d%s%n",
                daftarProduk[i].getKodeProduk(),
                daftarProduk[i].getNamaProduk(),
                daftarProduk[i].getProvider().getNamaProvider(),
                daftarProduk[i].getStok(),
                statusStok);
        }
    }

    static void riwayatTransaksi() {
        System.out.println("\n═══ RIWAYAT TRANSAKSI ═══");
        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        // Perulangan
        for (int i = 0; i < jumlahTransaksi; i++) {
            System.out.println("\nTransaksi ke-" + (i + 1) + ":");
            daftarTransaksi[i].tampilkanStruk();
        }
    }

    static void laporan() {
        System.out.println("\n═══ LAPORAN PENJUALAN & KEUNTUNGAN ═══");
        if (jumlahTransaksi == 0) {
            System.out.println("Belum ada transaksi.");
            return;
        }

        double totalPendapatan = 0;
        double totalKeuntungan = 0;
        int jumlahTrxPulsa = 0;
        int jumlahTrxData  = 0;

        // Perulangan hitung laporan
        for (int i = 0; i < jumlahTransaksi; i++) {
            totalPendapatan += daftarTransaksi[i].getTotalBayar();
            totalKeuntungan += daftarTransaksi[i].getTotalKeuntungan(); // Polymorphism
            // Seleksi jenis produk
            if (daftarTransaksi[i].getProduk() instanceof PaketData) {
                jumlahTrxData++;
            } else {
                jumlahTrxPulsa++;
            }
        }

        System.out.println("┌────────────────────────────────────────┐");
        System.out.println("│          RINGKASAN LAPORAN             │");
        System.out.println("├────────────────────────────────────────┤");
        System.out.printf("│ Total Transaksi       : %-15d│%n", jumlahTransaksi);
        System.out.printf("│ Transaksi Pulsa       : %-15d│%n", jumlahTrxPulsa);
        System.out.printf("│ Transaksi Paket Data  : %-15d│%n", jumlahTrxData);
        System.out.printf("│ Total Pendapatan      : Rp %-12.0f│%n", totalPendapatan);
        System.out.printf("│ Total Keuntungan      : Rp %-12.0f│%n", totalKeuntungan);
        System.out.println("└────────────────────────────────────────┘");
    }
}
