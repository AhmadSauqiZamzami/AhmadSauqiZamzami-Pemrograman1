package projek_pt7;
import java.util.Scanner;

public class latihan_1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int kehadiran;
        int nilai;

        System.out.print("Masukkan Kehadiran: ");
        kehadiran = input.nextInt();
        
        System.out.print("Masukkan Nilai Akhir: ");
        nilai = input.nextInt();

        if(nilai >= 80){
            System.out.println("Grade A");
        }else if(nilai >= 70){
            System.out.println("Grade B");
        }else if(nilai >= 60){
            System.out.println("Grade C");
        }else if(nilai >= 55){
            System.out.println("Grade D");
        }else{
            System.out.println("Grade E");
        }

        input.close();
    }
}
