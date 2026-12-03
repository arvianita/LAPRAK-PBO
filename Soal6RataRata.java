import java.util.Scanner;

// Objek yang dikembalikan oleh method
class Hasil {
    int banyakData;
    double total;
    double rataRata;

    Hasil(int banyakData, double total, double rataRata) {
        this.banyakData = banyakData;
        this.total = total;
        this.rataRata = rataRata;
    }
}

class DataNilai {
    private double[] nilai;

    // Constructor menerima sejumlah nilai
    DataNilai(double[] nilai) {
        this.nilai = nilai;
    }

    // Objek sebagai nilai kembali
    Hasil hitungRataRata() {
        double total = 0;
        for (double n : nilai) {
            total += n;
        }
        return new Hasil(nilai.length, total, total / nilai.length);
    }
}

public class Soal6RataRata {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Banyak nilai: ");
        int n = in.nextInt();

        double[] data = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Nilai ke-" + (i + 1) + ": ");
            data[i] = in.nextDouble();
        }

        DataNilai dn = new DataNilai(data);
        Hasil h = dn.hitungRataRata();

        System.out.println("Banyak data : " + h.banyakData);
        System.out.println("Total       : " + h.total);
        System.out.println("Rata-rata   : " + h.rataRata);
    }
}
