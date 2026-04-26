import java.util.Scanner;

public class tugas_2 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double nilai, total = 0;
        char pilihan;

        do{
            System.out.print("Masukkan nilai mahasiswa: ");
            nilai = input.nextDouble();

            total += nilai;

            System.out.print("Inging input lagi kah? (y/t): ");
            pilihan = input.next().charAt(0);


        }while (pilihan == 'y' || pilihan == 'Y');
        
        System.out.println("Total nilai mahasiswa: " + total);

        System.out.println("Program Selesai!.");
        input.close();
    }
    
}
