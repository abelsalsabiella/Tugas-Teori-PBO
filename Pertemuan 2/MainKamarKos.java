import java.util.Scanner;

public class MainKamarKos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Objek 1: menggunakan constructor dengan parameter
        KamarKos kamar1 = new KamarKos("A1", "Standard", 50000, "tersedia", "Kamar mandi, TV, AC, dan kamar mandi pribadi");
        System.out.println("=== Informasi Kamar 1 (Constructor dengan parameter) ===");
        kamar1.tampilkanInformasiKamar();
        kamar1.cekKetersediaan();
        kamar1.ubahStatus("tidak tersedia");
        kamar1.cekKetersediaan();

        System.out.println();

        // Objek 2: menggunakan constructor tanpa parameter, lalu set manual
        KamarKos kamar2 = new KamarKos(); // no-args constructor
        kamar2.nomorKamar = "A2";
        kamar2.tipeKamar = "Deluxe";
        kamar2.hargaSewa = 80000;
        kamar2.status = "tersedia";
        kamar2.fasilitas = "Kamar mandi, TV, AC, dan kamar mandi pribadi";
        System.out.println("=== Informasi Kamar 2 (Constructor tanpa parameter, isi manual) ===");
        kamar2.tampilkanInformasiKamar();
        kamar2.cekKetersediaan();
        kamar2.ubahStatus("tidak tersedia");
        kamar2.cekKetersediaan();

        System.out.println();

        // Objek 3: menggunakan constructor dengan input Scanner
        System.out.println("=== Input Data Kamar Kos Baru ===");
        System.out.print("Masukkan nomor kamar : ");
        String nomorKamar = scanner.nextLine();
        System.out.print("Masukkan tipe kamar  : ");
        String tipeKamar = scanner.nextLine();
        System.out.print("Masukkan harga sewa  : ");
        int hargaSewa = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Masukkan status      : ");
        String status = scanner.nextLine();
        System.out.print("Masukkan fasilitas   : ");
        String fasilitas = scanner.nextLine();

        KamarKos kamar3 = new KamarKos(nomorKamar, tipeKamar, hargaSewa, status, fasilitas);
        System.out.println("\n=== Informasi Kamar 3 (Constructor dengan parameter dari Scanner) ===");
        kamar3.tampilkanInformasiKamar();
        kamar3.cekKetersediaan();
        kamar3.ubahStatus("tidak tersedia");
        kamar3.cekKetersediaan();

        scanner.close();
    }
}
