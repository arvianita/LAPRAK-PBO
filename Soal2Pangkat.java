import java.util.Scanner;

class Pangkat {
    private double basis;
    private int eksponen;

    Pangkat(double basis, int eksponen) {
        this.basis = basis;
        this.eksponen = eksponen;
    }

    double hitung() {
        double hasil = 1;
        for (int i = 0; i < Math.abs(eksponen); i++) {
            hasil *= basis;
        }
        return eksponen >= 0 ? hasil : 1 / hasil;
    }
}

public class Soal2Pangkat {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Masukkan bilangan basis : ");
        double basis = in.nextDouble();
        System.out.print("Masukkan pangkat        : ");
        int eksponen = in.nextInt();

        Pangkat p = new Pangkat(basis, eksponen);
        System.out.println(basis + " ^ " + eksponen + " = " + p.hitung());
    }
}
