package P15;

import java.util.Scanner;

public class NilaiMhs05 {
    static Scanner sc = new Scanner(System.in);

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }

    static double inputNilai(String label) {
        while (true) {
            System.out.print(label + ": ");
            double nilai = sc.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid, ulangi!");
        }
    }

    public static void main(String[] args) {
        int jumlah = 0, lulus = 0, tidakLulus = 0;
        String lagi;

        do {
            System.out.print("Nama: ");
            String nama = sc.nextLine();
            double kuis = inputNilai("Nilai Kuis");
            double uts = inputNilai("Nilai UTS");
            double uas = inputNilai("Nilai UAS");

            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < tugas.length; i++) {
                tugas[i] = inputNilai("Nilai Tugas " + (i + 1));
                totalTugas += tugas[i];
            }

            double na = hitungNilaiAkhir(kuis, uts, uas, totalTugas / tugas.length);
            String status = tentukanStatus(na);
            System.out.printf("NA %s = %.2f (%s)%n", nama, na, status);

            jumlah++;
            if (status.equals("LULUS")) {
                lulus++;
            } else {
                tidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            lagi = sc.next();
            sc.nextLine();
        } while (lagi.equalsIgnoreCase("y"));

        System.out.println("\nJumlah mahasiswa : " + jumlah);
        System.out.println("Jumlah lulus     : " + lulus);
        System.out.println("Jumlah tidak lulus: " + tidakLulus);
    }
}
