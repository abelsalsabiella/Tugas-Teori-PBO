public class Demo {
    public static void main(String[] args) {
        Mobil mb1 = new Mobil(); // membuat objek mb1 dari class Mobil

        // set merek 
        mb1.setMerek("Honda");
        //akses merek
        System.out.println("Merek mobil: " + mb1.getMerek());

        //set kecepatan
        mb1.setKecepatan(100);
        //akses kecepatan
        System.out.println("Kecepatan mobil: " + mb1.getKecepatan());

        System.out.println("\nBerikut informasi mobil: ");
        mb1.tampilkanInfo();
    }
}
