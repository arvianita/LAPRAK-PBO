import java.util.Scanner;

class Biner {
    private int angka;

    Biner(int angka) {
        this.angka = angka;
    }

    String konversi() {
        if (angka == 0) return "0";
        String hasil = "";
        int sisa = angka;
        while (sisa > 0) {
            hasil = (sisa % 2) + hasil;
            sisa /= 2;
        }
        return hasil;
    }
}

public class Soal3Biner {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        int n = in.nextInt();

        Biner b = new Biner(n);
        System.out.println("Biner dari " + n + " = " + b.konversi());
    }
}
