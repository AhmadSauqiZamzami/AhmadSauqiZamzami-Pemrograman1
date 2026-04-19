package projek_pt7;
import java.util.Scanner;

public class tugas_1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int pilihan;

        System.out.println("=== Silahkan Pilih Menu ===");
        System.out.println("1. Hitung Pengeluaran 7 hari");
        System.out.println("2. Hitung Nilai Mahasiswa");
        System.out.println("Silahkan pilih Menu (1/2): ");
        pilihan = input.nextInt();

        switch (pilihan){

            case 1:
                double totalMakan = 0, totalTransport = 0, totalBelanja = 0, totalSemua = 0;
                String[] hari = {"Senin","Selasa","Rabu","Kamis","Jumat","Sabtu","Minggu"};

                for(int i = 0; i < 7; i++ ){
                    System.out.println("\nHari " + (i+1) + " (" + hari[i] + ")");
                    System.out.println("Biaya Makan: Rp ");
                    double makan = input.nextDouble();
                    System.out.println("Biaya Transport: Rp ");
                    double transport = input.nextDouble();
                    System.out.println("Biaya Belanja: Rp ");
                    double belanja = input.nextDouble();

                    double total = makan + transport + belanja;

                    totalMakan += makan;
                    totalTransport += transport;
                    totalBelanja += belanja;
                    totalSemua += total;

                }

                System.out.println("=== Total Pengeluaran 7 Hari ===");
                System.out.println("Total Makan  : Rp " + totalMakan);
                System.out.println("Total Transport  : Rp " + totalTransport);
                System.out.println("Total Belanja  : Rp " + totalBelanja);
                System.out.println("Total Semua  : Rp " + totalSemua);

                System.out.println("=== PERSENTASE ===");
                System.out.println("Makan  : " + (totalMakan/totalSemua * 100) + "%");
                System.out.println("Transport  : " + (totalTransport/totalSemua * 100) + "%");
                System.out.println("Belanja  : " + (totalBelanja/totalSemua * 100) + "%");
                break;
            
            
            
            case 2:
                int realisasi = 21;

                System.out.println("Masukkan Jumlah Kehadiran: ");
                int hadir = input.nextInt();
                System.out.println("Masukkan Nilai Tugas: ");
                double tugas = input.nextDouble();
                System.out.println("Masukkan Nilai UTS: ");
                double uts = input.nextDouble();
                System.out.println("Masukkan Niai UAS: ");
                double uas = input.nextDouble();
                
                double presensi = ((double) hadir / realisasi) * 100;
                double nilaiAkhir = (presensi * 0.10) + (tugas * 0.20) + (uts * 0.30) + (uas * 0.40);

                String grade;
                if (hadir < 16){
                    if(nilaiAkhir < 55){
                        grade = "E";
                    } else {
                        grade = "D";
                    } 
                } else {
                    if(nilaiAkhir >= 80){
                        grade = "A";
                    }else if (nilaiAkhir >= 70){
                        grade = "B";  
                    }else if (nilaiAkhir >= 60){
                        grade = "C";
                    }else if (nilaiAkhir >= 55){
                        grade = "D";
                    }else {
                        grade = "E";
                    }  
                }

                System.out.println("=== Nilai AKhir ===");
                System.out.println("Presensi : " + presensi);
                System.out.println("Nilai Akhir : " + nilaiAkhir);
                System.out.println("Grade : " + grade);
                break;

                default:
                    System.out.println("Pilihan Kamu Tidak Valid!.");
        }

        input.close();
    }
    
}
