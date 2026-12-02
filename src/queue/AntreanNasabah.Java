package queue;
import java.util.Queue;
import java.util.ArrayDeque;

public class AntreanNasabah {
    public static void main (String[] args) {
        Queue<String> A = new ArrayDeque<>();
        A.add("Dini");
        A.add("Arsila");
        System.out.println("Antrean Awal : " + A);
        System.out.println("Dilayani : " + A.remove());
        A.add("Nafiz");
        A.add("Alfiz");
        A.add("Dila");
        A.add("Euis");
        System.out.println("Antrean Sekarang : " + A);
        System.out.println("Dilayani : " + A.remove());
        System.out.println("Antrean Akhir : " + A);
    }
}