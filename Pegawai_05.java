package P15;

import java.util.Scanner;

public class Pegawai_05 {
    public static int cariJamTerbanyak(int[] jam) {
        int terbanyak = jam[0];
        for (int j : jam) {
            if (j > terbanyak) {
                terbanyak = j;
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Jumlah pegawai: ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[n];
        int[][] jamKerja = new int[n][5];

        for (int i = 0; i < n; i++) {
            System.out.print("Nama pegawai " + (i + 1) + ": ");
            nama[i] = sc.nextLine();
            for (int j = 0; j < 5; j++) {
                while (true) {
                    System.out.print("  Jam hari " + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] >= 0 && jamKerja[i][j] <= 12) {
                        break;
                    }
                    System.out.println("Jam tidak valid, ulangi!");
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== Rekap Pegawai ===");
        for (int i = 0; i < n; i++) {
            int total = 0;
            for (int jam : jamKerja[i]) {
                total += jam;
            }
            System.out.println(nama[i] + ": total " + total + ", terbanyak " + cariJamTerbanyak(jamKerja[i])
                    + ", " + tentukanStatusLembur(total));
        }

        System.out.println("\n=== Total Jam per Hari ===");
        int hariTertinggi = 0;
        int totalTertinggi = -1;
        for (int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < n; i++) {
                totalHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalHari);
            if (totalHari > totalTertinggi) {
                totalTertinggi = totalHari;
                hariTertinggi = j + 1;
            }
        }
        System.out.println("Hari tertinggi: hari " + hariTertinggi);
    }
}
 {
    
}
