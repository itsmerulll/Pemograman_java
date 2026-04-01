package id.ac.kampus;

// 1. ABSTRACTION: Interface untuk layanan tambahan
interface LayananTambahan {
    void infoFasilitas();
}

// 1. ABSTRACTION: Abstract Class
abstract class Tiket {
    // 2. ENCAPSULATION: Variabel private & protected
    private String nomorKereta;
    protected String namaPenumpang;
    protected String rute; // Menambahkan atribut rute
    protected double hargaDasar;

    public Tiket(String nomorKereta, String namaPenumpang, String rute, double hargaDasar) {
        this.nomorKereta = nomorKereta;
        this.namaPenumpang = namaPenumpang;
        this.rute = rute;
        this.hargaDasar = hargaDasar;
    }

    // Encapsulation: Getter untuk mengambil data private
    public String getNomorKereta() {
        return nomorKereta;
    }

    // Abstract method: Logika hitung harga yang berbeda tiap kelas
    public abstract double hitungTotalHarga();
    
    // Method untuk menampilkan detail perjalanan
    public void cetakInfoPerjalanan() {
        System.out.println("No Kereta     : " + nomorKereta);
        System.out.println("Nama Penumpang: " + namaPenumpang);
        System.out.println("Rute          : " + rute);
    }
}

// 3. INHERITANCE: Kelas Ekonomi
class TiketEkonomi extends Tiket {
    public TiketEkonomi(String no, String nama, String rute, double harga) {
        super(no, nama, rute, harga);
    }

    // 4. POLYMORPHISM: Implementasi khusus Ekonomi
    @Override
    public double hitungTotalHarga() {
        return hargaDasar; // Harga tetap
    }
}

// 3. INHERITANCE & IMPLEMENTATION: Kelas Eksekutif
class TiketEksekutif extends Tiket implements LayananTambahan {
    private double biayaAsuransi = 20000;
    private double biayaMakan;

    public TiketEksekutif(String no, String nama, String rute, double harga, double makan) {
        super(no, nama, rute, harga);
        this.biayaMakan = makan;
    }

    // 4. POLYMORPHISM: Implementasi khusus Eksekutif
    @Override
    public double hitungTotalHarga() {
        // Harga dasar + makan + asuransi + pajak layanan 10%
        double total = hargaDasar + biayaMakan + biayaAsuransi;
        return total + (total * 0.1); 
    }

    @Override
    public void infoFasilitas() {
        System.out.println("Fasilitas VIP : AC Sentral, Kursi Tidur, dan Makan Malam.");
    }
}

// MAIN CLASS
public class SistemPenjualanTiket {
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("       SISTEM TIKET KERETA API INDONESIA      ");
        System.out.println("==============================================\n");

        // Membuat objek Tiket Ekonomi (Bandung - Yogyakarta)
        Tiket t1 = new TiketEkonomi("KA-TURANGGA-01", "Yugi Kusuma", "Bandung - Yogyakarta", 150000);
        
        // Membuat objek Tiket Eksekutif (Bandung - Yogyakarta)
        TiketEksekutif t2 = new TiketEksekutif("KA-ARGO-WILIS", "Syahrul Akbar", "Bandung - Yogyakarta", 400000, 50000);

        // Menampilkan data Tiket 1
        System.out.println("[ DATA TIKET EKONOMI ]");
        t1.cetakInfoPerjalanan();
        System.out.println("Total Bayar   : Rp" + t1.hitungTotalHarga());
        
        System.out.println("\n----------------------------------------------\n");

        // Menampilkan data Tiket 2
        System.out.println("[ DATA TIKET EKSEKUTIF ]");
        t2.cetakInfoPerjalanan();
        t2.infoFasilitas();
        System.out.println("Total Bayar   : Rp" + t2.hitungTotalHarga());
        
        System.out.println("\n==============================================");
    }
}