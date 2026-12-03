import java.util.Scanner;

class Faktorial {
    private int n;

    Faktorial(int n) {
        this.n = n;
    }

    long hitung() {
        long hasil = 1;
        for (int i = 2; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }
}

public class Soal1Faktorial {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan: ");
        int n = in.nextInt();
        if (n < 0) {
            System.out.println("Faktorial tidak terdefinisi untuk bilangan negatif.");
        } else {
            Faktorial f = new Faktorial(n);
            System.out.println(n + "! = " + f.hitung());
        }
    }
}
