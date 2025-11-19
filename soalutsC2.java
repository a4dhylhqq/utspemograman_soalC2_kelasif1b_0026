import java.util.Scanner;

public class soalutsC2 {
    public static void main (String[]args) {

        Scanner ns = new Scanner(System.in);

        System.out.println("Pendapatan Freelancer Desain Grafis");

        double jumlah_proyek,tarif,bonus,langganan,internet;

        System.out.print("jumlah proyek yang di selesaikan : ");
        jumlah_proyek = ns.nextDouble();
        System.out.print("tarif per proyek : ");
        tarif = ns.nextDouble();
        System.out.print("bonus revisi : ");
        bonus = ns.nextDouble();
        System.out.print("biaya langganan aplikasi desain : ");
        langganan = ns.nextDouble();
        System.out.print("biaya internet : ");
        internet = ns.nextDouble();

        double jumlah_pendapatan =  tarif + bonus + langganan + internet ;
        double hasil_potongan  = jumlah_pendapatan *0.12;
        double gaji_bersih = hasil_potongan - langganan - internet  + bonus ;
        
        

        System.out.print("==menu tampilan==");
        System.out.print("gaji bersih : " + gaji_bersih);


    }
}