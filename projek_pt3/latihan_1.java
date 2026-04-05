package projek_pt3;
import java.util.Scanner;

//Input & Output
public class latihan_1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan pesan yg ingin kamu sampaikan:  ");
        String pesan = input.nextLine();

        System.out.println("Ini yang kamu sampaikan: " + pesan );
        
        input.close();
    
    }
    
}