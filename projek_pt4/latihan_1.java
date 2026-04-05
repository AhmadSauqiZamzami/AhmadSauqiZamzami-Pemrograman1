package projek_pt4;
import java.util.Scanner;

public class latihan_1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int realisasi = 21;

        System.out.print("Masukkan jumlah kehadiran: ");
        int hadir = input.nextInt();

        double presensi =((double) hadir / realisasi) * 100;

        System.out.print("Masukkan nilai Tugas: ");
        double tugas = input.nextDouble();
        System.out.print("Masukkan nilai UTS: ");
        double uts = input.nextDouble();
        System.out.print("Masukkan nilai UAS: ");
        double uas = input.nextDouble(); 

        double bobotPresensi = 0.10;
        double bobotTugas = 0.20;
        double bobotUTS = 0.30;
        double bobotUAS = 0.40;

        double nilaiAkhir = (presensi * bobotPresensi) + (tugas * bobotTugas) + (uts * bobotUTS) + (uas * bobotUAS);

        System.out.println("Nilai Presensi : " + presensi);
        System.out.println("Nilai Tugas : " + tugas);
        System.out.println("Nilai UTS : " + uts);
        System.out.println("Nilai UAS : " + uas);
        System.out.println("Total Nilai AKhir : " + nilaiAkhir);

        input.close();
    }
    
}
