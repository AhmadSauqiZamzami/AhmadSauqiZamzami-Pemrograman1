package projek_pt5;
import java.util.Scanner;

//Program Struktur if-else
public class latihan_2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Sebuah Bilangan Bulat yang kamu mau: ");
        int bilangan = input.nextInt();

        if(bilangan % 2 == 0){
            System.out.println("Bilangan kamu: " + bilangan + "adalah bilangan Genap" );
        }else {
            System.out.println("Bilangan kamu: " + bilangan + "adalah bilangan Ganjil");
        }
        
        System.out.println("Program selesai!");
        input.close();
    }
    
}
