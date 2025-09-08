import java.util.Scanner;

public class MainBuku {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Buku pertama (pakai constructor dengan parameter)
        Buku buku1 = new Buku("Pemrograman Java", "John Doe", 500, 2022, "Pemrograman");
        System.out.println("Informasi Buku 1: ");
        buku1.tampilkanInformasiBuku();
        buku1.pinjamBuku();
        System.out.println();

        // Buku kedua (pakai constructor tanpa parameter)
        Buku buku2 = new Buku();
        buku2.judul = "Pemrograman Python";
        buku2.pengarang = "Jane Doe";
        buku2.jumlahHalaman = 600;
        buku2.tahunTerbit = 2021;
        buku2.kategori = "Pemrograman";
        System.out.println("Informasi Buku 2: ");
        buku2.tampilkanInformasiBuku();
        buku2.pinjamBuku();
        buku2.bacaHalaman(50);
        System.out.println();

        // Buku ketiga (pakai input Scanner)
        Buku buku3 = new Buku();
        System.out.println("Masukkan data Buku 3: ");
        System.out.print("Judul: ");
        buku3.judul = scanner.nextLine();
        System.out.print("Pengarang: ");
        buku3.pengarang = scanner.nextLine();
        System.out.print("Jumlah Halaman: ");
        buku3.jumlahHalaman = scanner.nextInt();
        System.out.print("Tahun Terbit: ");
        buku3.tahunTerbit = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Kategori: ");
        buku3.kategori = scanner.nextLine();

        System.out.println("\nInformasi Buku 3: ");
        buku3.tampilkanInformasiBuku();

        buku3.bacaHalaman(100);

        scanner.close();
    }
}
