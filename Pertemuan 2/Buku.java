public class Buku {
    // atribut - Judul, Pengarang, Jumlah Halaman, TahunTerbit, Kategori
    String judul;
    String pengarang;
    int jumlahHalaman;
    int tahunTerbit;
    String kategori;
    boolean dipinjam; // untuk status buku
    
    // konstruktor no parameter
    public Buku() {}
    // konstruktor with parameter
    public Buku(String judul, String pengarang, int jumlahHalaman, int tahunTerbit, String kategori) {
        this.judul = judul;
        this.pengarang = pengarang;
        this.jumlahHalaman = jumlahHalaman;
        this.tahunTerbit = tahunTerbit;
        this.kategori = kategori;
    }

    // method tampil info
    public void tampilkanInformasiBuku() {
        System.out.println("Judul: " + judul);
        System.out.println("Pengarang: " + pengarang);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
        System.out.println("Tahun Terbit: " + tahunTerbit);
        System.out.println("Kategori: " + kategori);
    }
        // method baca halaman
    public void bacaHalaman(int nomorHalaman) {
        if (!dipinjam) {
            System.out.println("Buku harus dipinjam terlebih dahulu sebelum bisa dibaca.");
        } else if (nomorHalaman > 0 && nomorHalaman <= jumlahHalaman) {
            System.out.println("Membaca halaman " + nomorHalaman + " dari buku " + judul);
        } else {
            System.out.println("Nomor halaman tidak valid.");
        }
    }

    // method pinjam buku akan mengubah status jadi dipinjam
    public void pinjamBuku() {
        if (!dipinjam) {
            dipinjam = true;
            System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
        } else {
            System.out.println("Buku \"" + judul + "\" sudah dipinjam orang lain.");
        }
    }
}
