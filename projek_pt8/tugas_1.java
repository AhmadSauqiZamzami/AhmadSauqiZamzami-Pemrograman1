import java.util.Scanner;

public class tugas_1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        char pilihan;
        double nilai;

        do{
            System.out.print("Masukkan nilai mahasiswa: ");
            nilai = input.nextDouble();

            System.out.println("Nilai yang diinput: " + nilai);

            System.out.print("Ingin input lagi kah? (y/t): ");
            pilihan = input.next().charAt(0);

        }while (pilihan == 'y' || pilihan == 'Y');

        System.out.println("Program Selesai!.");
        input.close();
    }
    
}
