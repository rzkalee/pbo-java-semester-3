package queue;

public class Antrean {
    protected int depan, belakang;
    protected int maksElemen;
    protected String[] data;

    public Antrean(int ukuran) {
        depan = -1;
        belakang = -1;
        maksElemen = ukuran;
        data = new String[ukuran];
    }

    public void add (String x) {
        int posisiBelakang;
        if (belakang == maksElemen - 1) {
            posisiBelakang = 0;
        } else {
            posisiBelakang = belakang + 1;
        }
        if (posisiBelakang == depan) {
            System.out.println("Keterangan : Antrean penuh");
            System.out.println(x + " tidak dapat ditambahkan");
        } else {
            belakang = posisiBelakang;
            data[belakang] = x;
        }
    }

    public String remove() {
        if (depan == maksElemen - 1) {
            depan = 0;
            belakang = -1;
        } else {
            depan = depan + 1;
        }
        return data[depan];
    }
    
    public boolean empty() {
        if (depan == belakang) {
            return true;
        } else {
            return false;
        }
    }
    
    public void tampilkanKapasitas() {
        System.out.println("Kapasitas Antrean : " + maksElemen);
    }
}