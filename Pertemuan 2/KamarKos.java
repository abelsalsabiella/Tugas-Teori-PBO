public class KamarKos {
    // atribut Nomor Kamar, tipeKamar, Harga Sewa, Status, Fasilitas
    String nomorKamar;
    String tipeKamar;
    int hargaSewa;
    String status;
    String fasilitas;
    // konstruktor no parameter
    public KamarKos() {}
    // konstruktor with parameter
    public KamarKos(String nomorKamar, String tipeKamar, int hargaSewa, String status, String fasilitas) {
        this.nomorKamar = nomorKamar;
        this.tipeKamar = tipeKamar;
        this.hargaSewa = hargaSewa;
        this.status = status;
        this.fasilitas = fasilitas;
    }
    // method Menampilkan informasi kamar
    public void tampilkanInformasiKamar() {
        System.out.println("Nomor Kamar: " + nomorKamar);
        System.out.println("Tipe Kamar: " + tipeKamar);
        System.out.println("Harga Sewa: " + hargaSewa);
        System.out.println("Status: " + status);
        System.out.println("Fasilitas: " + fasilitas);
    }

    // method Cek Ketersediaan
    public void cekKetersediaan() {
        if (status.equals("tersedia")) {
            System.out.println("Kamar tersedia.");
        } else {
            System.out.println("Kamar tidak tersedia.");
        }
    }

    // method Ubah status
    public void ubahStatus(String status) {
        this.status = status;
    }

}
