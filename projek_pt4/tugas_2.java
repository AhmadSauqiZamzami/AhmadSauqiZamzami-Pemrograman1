package projek_pt4 ;
import java.util.Scanner;

public class tugas_2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan Panjang: ");
        int panjang = input.nextInt();
        System.out.print("Masukkan Lebar: ");
        int lebar = input.nextInt();

        int luas = panjang * lebar;

        System.out.println("Luas persegi panjang adalah: " + luas);

        input.close();
    }
    
}
