// Ini adalah Abstract Class
abstract class BangunDatar {
    String warna;

    // Method abstract: Tidak ada isi, wajib diisi oleh anak class
    abstract double hitungLuas();

    // Method reguler: Boleh ada isinya
    void info() {
        System.out.println("Ini adalah sebuah bentuk bangun datar.");
    }
}

// Class turunan (Concrete Class)
class Persegi extends BangunDatar {
    double sisi;

    Persegi(double sisi) {
        this.sisi = sisi;
    }

    // Wajib mengimplementasikan method abstract dari induk
    @Override
    double hitungLuas() {
        return sisi * sisi;
    }
}

// Cara Penggunaan
public class Ironi {
    public static void main(String[] args) {
        // BangunDatar bd = new BangunDatar(); // Ini bakal ERROR karena abstract
        
        Persegi kotak = new Persegi(5);
        kotak.info();
        System.out.println("Luas persegi: " + kotak.hitungLuas());
    }
}