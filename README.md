# Sistem Penjualan Pulsa & Paket Data

Proyek ini adalah aplikasi sistem penjualan pulsa dan paket data menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini mensimulasikan sistem penjualan pulsa dan paket data di konter CepetIsi Banjarmasin. Program menerima input berupa pilihan produk, data pembeli, dan nomor HP tujuan, kemudian memberikan output berupa struk transaksi lengkap dengan total bayar dan laporan keuntungan. Tersedia dua jenis produk yaitu pulsa biasa (class Produk) dan paket data (class PaketData) yang memiliki atribut tambahan seperti kuota, masa berlaku, dan bonus kuota.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overloading, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Provider`, `Produk`, `PaketData`, `Pelanggan`, dan `Transaksi` adalah contoh dari class.

```java
public class Provider {
    ...
}
public class Produk {
    ...
}
public class PaketData extends Produk {
    ...
}
public class Pelanggan {
    ...
}
public class Transaksi {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `new Pelanggan(...)`, `new Produk(...)`, `new PaketData(...)`, dan `new Transaksi(...)` adalah contoh pembuatan object.

```java
Pelanggan pelanggan = new Pelanggan(idP, nama, noHp);
Transaksi trx = new Transaksi(idT, pelanggan, produk, jumlah, tanggal);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `kodeProduk`, `namaProduk`, `stok`, `hargaModal`, `hargaJual`, `kuotaUtama`, dan `masaBerlaku` adalah contoh atribut.

```java
private String kodeProduk;
private String namaProduk;
private Provider provider;
private int stok;
protected double hargaModal;
protected double hargaJual;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Produk` dan `PaketData`.

```java
public Produk(String kodeProduk, String namaProduk, Provider provider,
              int stok, double hargaModal, double hargaJual) {
    this.kodeProduk = kodeProduk;
    this.namaProduk = namaProduk;
    this.provider   = provider;
    this.stok       = stok;
    this.hargaModal = hargaModal;
    this.hargaJual  = hargaJual;
}

public PaketData(String kodeProduk, String namaProduk, Provider provider,
                 int stok, double hargaModal, double hargaJual,
                 String kuotaUtama, int masaBerlaku, double bonusKuota) {
    super(kodeProduk, namaProduk, provider, stok, hargaModal, hargaJual);
    this.kuotaUtama  = kuotaUtama;
    this.masaBerlaku = masaBerlaku;
    this.bonusKuota  = bonusKuota;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setStok`, `setHargaJual`, `setNamaProduk`, dan `setStatus` adalah contoh method mutator.

```java
public void setStok(int stok)              { this.stok = stok; }
public void setHargaJual(double hargaJual) { this.hargaJual = hargaJual; }
public void setStatus(String status)       { this.status = status; }
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getStok`, `getHargaJual`, `getNamaProduk`, `getKuotaUtama`, dan `getMasaBerlaku` adalah contoh method accessor.

```java
public int getStok()           { return stok; }
public double getHargaJual()   { return hargaJual; }
public String getKuotaUtama()  { return kuotaUtama; }
public int getMasaBerlaku()    { return masaBerlaku; }
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, semua atribut di setiap class dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```java
private String kodeProduk;
private String namaProduk;
private Provider provider;
private int stok;
protected double hargaModal;
protected double hargaJual;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `PaketData` mewarisi `Produk` dengan sintaks `extends`.

```java
public class PaketData extends Produk {
    private String kuotaUtama;
    private int masaBerlaku;
    private double bonusKuota;
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi, polymorphism bisa berbentuk Overloading ataupun Overriding. Pada kode ini, method `hitungKeuntungan()` di `PaketData` merupakan override dari method `hitungKeuntungan()` di `Produk`, karena paket data memiliki bonus margin 5% tambahan. Method `getInfoProduk()` juga di-override untuk menampilkan informasi kuota dan masa berlaku.

```java
// Method di class Produk (parent)
public double hitungKeuntungan() {
    return hargaJual - hargaModal;
}

// Override di class PaketData (child)
@Override
public double hitungKeuntungan() {
    double keuntunganDasar = hargaJual - hargaModal;
    double bonusMargin = hargaModal * 0.05;
    return keuntunganDasar + bonusMargin;
}

// Override getInfoProduk() untuk tampil info kuota
@Override
public String getInfoProduk() {
    return String.format("[%s] %-25s | %s | Stok: %d | Harga: Rp %.0f | %s/%d hari",
        getKodeProduk(), getNamaProduk(), getProvider().getNamaProvider(),
        getStok(), getHargaJual(), kuotaUtama, masaBerlaku);
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `switch` pada menu utama, seleksi `if` untuk validasi input dan cek stok, serta `instanceof` untuk membedakan jenis produk.

```java
switch (pilihan) {
    case 1: lihatSemuaProduk();      break;
    case 2: lihatProdukByProvider(); break;
    case 3: beliPulsa();             break;
    case 4: beliPaketData();         break;
    ...
}

if (produk.getStok() <= 0)
    throw new IllegalArgumentException("Stok produk habis!");

if (daftarTransaksi[i].getProduk() instanceof PaketData) {
    jumlahTrxData++;
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk menampilkan produk, memfilter produk per provider, menampilkan stok, dan menghitung laporan.

```java
for (int i = 0; i < daftarProduk.length; i++) {
    if (!(daftarProduk[i] instanceof PaketData)) {
        System.out.println(daftarProduk[i].getInfoProduk());
    }
}

for (int i = 0; i < jumlahTransaksi; i++) {
    totalPendapatan += daftarTransaksi[i].getTotalBayar();
    totalKeuntungan += daftarTransaksi[i].getTotalKeuntungan();
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` serta `System.out.printf` untuk menampilkan output.

```java
Scanner scanner = new Scanner(System.in);
System.out.print("Nama Pembeli   : ");
String nama = scanner.nextLine().trim();

System.out.println("✅ Transaksi berhasil!");
System.out.printf("  TOTAL BAYAR  : Rp %.0f%n", getTotalBayar());
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `daftarTransaksi[]`, `daftarPelanggan[]`, `daftarProvider[]`, dan `daftarProduk[]` adalah contoh penggunaan array.

```java
static Transaksi[] daftarTransaksi = new Transaksi[200];
static Pelanggan[] daftarPelanggan = new Pelanggan[100];
static Provider[]  daftarProvider  = {
    new Provider("TLS", "Telkomsel", "4G/5G"),
    new Provider("IND", "Indosat",   "4G/5G"),
    new Provider("XL",  "XL Axiata", "4G"),
    ...
};
static Produk[] daftarProduk = {
    new Produk("TLS-P5",  "Pulsa Telkomsel 5rb",  daftarProvider[0], 100, 4500, 5500),
    new PaketData("TLS-D5", "Paket Data TLS 5GB", daftarProvider[0], 50, 30000, 35000, "5 GB", 30, 1),
    ...
};
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani `NumberFormatException`, `IllegalArgumentException`, dan `ArrayIndexOutOfBoundsException`.

```java
try {
    int pilihan = Integer.parseInt(scanner.nextLine().trim());
    if (nama.isEmpty())
        throw new IllegalArgumentException("Nama tidak boleh kosong!");
    if (noHp.length() < 10 || noHp.length() > 13)
        throw new IllegalArgumentException("Nomor HP tidak valid!");
    if (jumlah > produk.getStok())
        throw new IllegalArgumentException("Stok tidak mencukupi!");
} catch (NumberFormatException e) {
    System.out.println("⚠ Input tidak valid! Harap masukkan angka.");
} catch (IllegalArgumentException e) {
    System.out.println("⚠ Error: " + e.getMessage());
} catch (ArrayIndexOutOfBoundsException e) {
    System.out.println("⚠ Error: Kapasitas data penuh!");
}
```

## Usulan Nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Muhammad Azriel Wardana
NPM:  2410010289
