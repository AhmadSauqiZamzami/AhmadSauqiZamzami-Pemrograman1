package projek_pt5;
import java.util.Scanner;

//Program Struktur if
public class latihan_1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan umur kamu: ");
        int umur = input.nextInt();

        if(umur >= 18){
            System.out.println("Kamu Sudah Dewasan!");
        }
        if(umur < 17){
            System.out.println("Kamu Masih Kecil!");
        }
        
        input.close();
    
    }

    
}
