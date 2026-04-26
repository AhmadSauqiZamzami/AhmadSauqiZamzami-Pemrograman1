import java.util.Scanner;

public class tugas_3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double nilai, total = 0;
        int jumlahdata = 0;
        char pilihan;

        do{
            System.out.print("Masukkan nilai mahasiswa: ");
            nilai = input.nextDouble();

            total += nilai;
            jumlahdata++;

            System.out.print("Ingin input lagi kah? (y/t): ");
            pilihan = input.next().charAt(0);


        }while (pilihan == 'y' || pilihan == 'Y');

        if (jumlahdata > 0){
            double Ratarata = total / jumlahdata;
            System.out.println("Rata-rata nilai mahasiswa: " + Ratarata);
        } else {
            System.out.println("Tidak ada data yg diinput.");
        }
        System.out.println("Program Selesai!.");
        input.close();
    }
    
}
