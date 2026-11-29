package stack;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<String> T = new Stack<>();
        push(T, "Java");
        push(T, "Visual Studio");
        pop(T);
        push(T, "Statistik");
        push(T, "MS Office");
        push(T, "B. Indonesia");
        push(T, "B. Inggris");
        pop(T);
        pop(T);
        pop(T);
        push(T, "Fisika");
        push(T, "Sistem Informasi");
        pop(T);
        push(T, "Kewirausahaan");
        push(T, "Struktur Data");
        System.out.println("Isi Stack : " + T);
        if (!T.isEmpty()) {
            System.out.println("Puncak (top): " + T.peek());
        }
    }

        public static void push(Stack<String> stack, String item) {
            stack.push(item);
        }

        public static void pop(Stack<String> stack) {
            if (!stack.isEmpty()) {
                System.out.println("Pop: " + stack.pop());
            } else {
                System.out.println("Pop: Stack kosong");
            }
        }
    }  