// File: Main.java

// 1. Abstract Parent Class
abstract class LayananStreaming {
    protected String namaLayanan;
    protected double hargaDasar;
    protected int maxPerangkat;

    public LayananStreaming(String namaLayanan, double hargaDasar, int maxPerangkat) {
        this.namaLayanan = namaLayanan;
        this.hargaDasar = hargaDasar;
        this.maxPerangkat = maxPerangkat;
    }

    // Abstract Method: Wajib diisi oleh subclass
    public abstract double hitungTotalTagihan(int durasiBulan);

    // Non-Abstract Method: Template pencetakan detail layanan
    public void tampilkanDetail(int durasiBulan) {
        System.out.println("Layanan      : " + namaLayanan);
        System.out.println("Max Perangkat: " + maxPerangkat + " Device");
        System.out.println("Durasi       : " + durasiBulan + " Bulan");
        System.out.println("Total Biaya  : Rp " + (long) hitungTotalTagihan(durasiBulan));
        System.out.println();
    }
}

// 2. Subclass PaketPelajar
class PaketPelajar extends LayananStreaming {
    public PaketPelajar(String namaLayanan, double hargaDasar, int maxPerangkat) {
        super(namaLayanan, hargaDasar, maxPerangkat);
    }

    @Override
    public double hitungTotalTagihan(int durasiBulan) {
        // Diskon 50% dari harga dasar
        return (hargaDasar * 0.5) * durasiBulan;
    }
}

// 3. Subclass PaketIndividu
class PaketIndividu extends LayananStreaming {
    public PaketIndividu(String namaLayanan, double hargaDasar, int maxPerangkat) {
        super(namaLayanan, hargaDasar, maxPerangkat);
    }

    @Override
    public double hitungTotalTagihan(int durasiBulan) {
        // Harga normal tanpa diskon atau biaya tambahan
        return hargaDasar * durasiBulan;
    }
}

// 4. Subclass PaketKeluarga
class PaketKeluarga extends LayananStreaming {
    public PaketKeluarga(String namaLayanan, double hargaDasar, int maxPerangkat) {
        super(namaLayanan, hargaDasar, maxPerangkat);
    }

    @Override
    public double hitungTotalTagihan(int durasiBulan) {
        // Harga dasar + biaya fitur Family Sharing Rp 20.000/bulan
        return (hargaDasar + 20000) * durasiBulan;
    }
}

// 5. Main Class (Public Class Utama)
public class Main {
    public static void main(String[] args) {
        LayananStreaming p1 = new PaketPelajar("Spotify Student", 55000, 1);
        LayananStreaming p2 = new PaketIndividu("Netflix Individual", 120000, 2);
        LayananStreaming p3 = new PaketKeluarga("YouTube Family", 100000, 5);

        int durasiBulan = 3; // Contoh durasi 3 bulan

        p1.tampilkanDetail(durasiBulan);
        p2.tampilkanDetail(durasiBulan);
        p3.tampilkanDetail(durasiBulan);
    }
}   