public class Mobil {
    //deklarasi variabel dengan private
    private String merek = "Honda";
    private int kecepatan;

    // method tampilkanInfo
    public void tampilkanInfo(){
        System.out.println("Merek       : " + merek);
        System.out.println("Kecepatan   : " + kecepatan);
    }

    // method set kecepatan
    public void setKecepatan(int kecepatan) {
        this.kecepatan = kecepatan;
    }

    // method get merek
    public String getMerek(){
        return merek;
    }

    // method set merek
    public void setMerek(String merek) {
        this.merek = merek;
    }

    // method get kecepatan
    public int getKecepatan(){
        return kecepatan;
    }
}
