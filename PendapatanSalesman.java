package tugaspbo;

import java.util.Scanner;

public class PendapatanSalesman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan pendapatan hari ini: Rp");
        double pendapatan = input.nextDouble();

        double jasa = 0, komisi = 0, total = 0;

        if (pendapatan <= 2000000) {
            jasa = 100000;
            komisi = 0.1 * pendapatan;
        } else if (pendapatan <= 5000000) {
            jasa = 200000;
            komisi = 0.15 * pendapatan;
        } else {
            jasa = 300000;
            komisi = 0.2 * pendapatan;
        }

        total = jasa + komisi;

        System.out.println("\n=== Pendapatan Salesman ===");
        System.out.println("Uang Jasa: Rp" + jasa);
        System.out.println("Komisi: Rp" + komisi);
        System.out.println("Total Pendapatan: Rp" + total);
    }
}
