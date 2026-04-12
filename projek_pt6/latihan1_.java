package projek_pt6;
import java.util.Scanner;

public class latihan1_ {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("MAsukkan Nilai Ujian kamu (0-100): ");
        int nilai = input.nextInt();

        if(nilai < 0 || nilai > 100){
            System.out.println("Input Nilai Tidak Valid, Masukkan Nilai (0-100).");
        }else if(nilai >= 80){
            System.out.println("Nilai kamu " + nilai + "= Grade A");
        }else if(nilai >= 70){
            System.out.println("Nilai kamu " + nilai + "= Grade B");
        }else if(nilai >= 60){
            System.out.println("Nilai kamu " + nilai + "= Grade C");
        }else if(nilai >= 50){
            System.out.println("Nilai kamu " + nilai + "= Grade D");
        }else{
            System.out.println("Nilai kamu " + nilai + "= Grade E (Kamu Tidak LULUS!.");
        }

        System.out.println("Program Selesai!.");
        input.close();

    }
    
}
