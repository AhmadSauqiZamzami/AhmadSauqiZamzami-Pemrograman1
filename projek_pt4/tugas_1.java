package projek_pt4;
import java.util.Scanner;

public class tugas_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double makan1, transport1, belanja1, total1;
        double makan2, transport2, belanja2, total2;
        double makan3, transport3, belanja3, total3;
        double makan4, transport4, belanja4, total4;
        double makan5, transport5, belanja5, total5;
        double makan6, transport6, belanja6, total6;
        double makan7, transport7, belanja7, total7;

        System.out.println("    Hari 1 (Senin)   ");
        System.out.print("Biaya Makan : Rp "); makan1 = input.nextDouble();
        System.out.print("Biaya Transport : Rp "); transport1 = input.nextDouble();
        System.out.print("Biaya Belanja : Rp "); belanja1 = input.nextDouble();
        total1 = makan1 + transport1 + belanja1;

        System.out.println("    Hari 2 (Selasa)   ");
        System.out.print("Biaya Makan : Rp "); makan2 = input.nextDouble();
        System.out.print("Biaya Transport : Rp "); transport2 = input.nextDouble();
        System.out.print("Biaya Belanja : Rp "); belanja2 = input.nextDouble();
        total2 = makan2 + transport2 + belanja2;

        System.out.println("    Hari 3 (Rabu)   ");
        System.out.print("Biaya Makan : Rp "); makan3 = input.nextDouble();
        System.out.print("Biaya Transport : Rp "); transport3 = input.nextDouble();
        System.out.print("Biaya Belanja : Rp "); belanja3 = input.nextDouble();
        total3 = makan3 + transport3 + belanja3;

        System.out.println("    Hari 4 (Kamis)   ");
        System.out.print("Biaya Makan : Rp "); makan4 = input.nextDouble();
        System.out.print("Biaya Transport : Rp "); transport4 = input.nextDouble();
        System.out.print("Biaya Belanja : Rp "); belanja4 = input.nextDouble();
        total4 = makan4 + transport4 + belanja4;

        System.out.println("    Hari 5 (Jum'at)   ");
        System.out.print("Biaya Makan : Rp "); makan5 = input.nextDouble();
        System.out.print("Biaya Transport : Rp "); transport5 = input.nextDouble();
        System.out.print("Biaya Belanja : Rp "); belanja5 = input.nextDouble();
        total5 = makan5 + transport5 + belanja5;

        System.out.println("    Hari 6 (Sabtu)   ");
        System.out.print("Biaya Makan : Rp "); makan6 = input.nextDouble();
        System.out.print("Biaya Transport : Rp "); transport6 = input.nextDouble();
        System.out.print("Biaya Belanja : Rp "); belanja6 = input.nextDouble();
        total6 = makan6 + transport6 + belanja6;

        System.out.println("    Hari 7 (Minggu)   ");
        System.out.print("Biaya Makan : Rp "); makan7 = input.nextDouble();
        System.out.print("Biaya Transport : Rp "); transport7 = input.nextDouble();
        System.out.print("Biaya Belanja : Rp "); belanja7 = input.nextDouble();
        total7 = makan7 + transport7 + belanja7;

        double TotalMakanSeminggu = makan1 + makan2 + makan3 + makan4 + makan5 + makan6 + makan7;
        double TotalTransportSeminggu = transport1 + transport2 + transport3 + transport4 + transport5 + transport6 + transport7;
        double TotalBelanjaSeminggu = belanja1 + belanja2 + belanja3 + belanja4 + belanja5 + belanja6 + belanja7;
        double TotalSemuaSeminggu = total1 + total2 + total3 + total4 + total5 + total6 + total7;

        System.out.println ("\n          REKAP PENGELUARAN 7 HARI          ");
        System.out.printf("Senin",  makan1, transport1, belanja1, total1);
        System.out.printf("Selasa",  makan2, transport2, belanja2, total2);
        System.out.printf("Rabu",  makan3, transport3, belanja3, total3);
        System.out.printf("Kamis",  makan4, transport4, belanja4, total4);
        System.out.printf("Jum'at",  makan5, transport5, belanja5, total5);
        System.out.printf("Sabtu",  makan6, transport6, belanja6, total6);
        System.out.printf("Minggu",  makan7, transport7, belanja7, total7);

        System.out.println("          AKUMULASI TOTAL 7 HARI          ");
        System.out.printf("Total Makan : Rp ", TotalMakanSeminggu );
        System.out.printf("Total Transport : Rp ", TotalTransportSeminggu );
        System.out.printf("Total Belanja : Rp ", TotalBelanjaSeminggu );
        System.out.printf("Total Semuanya : Rp ", TotalSemuaSeminggu );

        System.out.println("          PERSENTASE          ");
        System.out.printf("Makan",  TotalMakanSeminggu,  TotalSemuaSeminggu);
        System.out.printf("Transport",  TotalTransportSeminggu,  TotalSemuaSeminggu);
        System.out.printf("Belanja",  TotalBelanjaSeminggu,  TotalSemuaSeminggu);

        input.close();
    }
    
}
