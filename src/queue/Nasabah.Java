package queue;

public class Nasabah extends Antrean {
    public Nasabah (int ukuran) {
        super(ukuran);
    }
    public static void main(String[] args) {
        System.out.println("---------------------------------------------");
        System.out.println("PROGRAM ANTREAN NASABAH (FIFO)");
        System.out.println("---------------------------------------------");

        int kapasitas = 5;
        Nasabah daftarAntrean = new Nasabah(kapasitas);
        daftarAntrean.tampilkanKapasitas();
        daftarAntrean.add("Alfiz");
        daftarAntrean.add("Nafiz");
        daftarAntrean.add("Arsyila");
        daftarAntrean.add("Syifa");
        daftarAntrean.add("Dila");
        daftarAntrean.add("Euis");
        System.out.println("---------------------------------------------");
        System.out.println("URUTAN NASABAH YANG TELAH DILAYANI");
        System.out.println("---------------------------------------------");
        int no = 1;
        while (!daftarAntrean.empty()) {
            String nama = daftarAntrean.remove();
            System.out.println(no + ". " + nama);
            no++;
        }
        System.out.println("---------------------------------------------");
    }
}