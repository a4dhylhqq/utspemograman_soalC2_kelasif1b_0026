
import java.util.Scanner;

public class soalutsbagian2C2 {
    public static void main (String[]args){
        
        Scanner ns = new Scanner(System.in);
        double gajibersih;
        double gaji_tahun;
        double gaji_Bulanan;
        double langganan;
        double internet;
        double tarif;
        double bonus;
        double potBulanan = 0;
        double potTahun = 0;
        double potPlatfrom;
        boolean data_tersedia = false;
        boolean ulang=true;


        while(ulang) {
            System.out.println("Menampilkan menu :");
            System.out.println("1. Hitung Pendapatan Bersih Per Bulan");
            System.out.println("2. Hitung Pendapatan Bersih Per Tahun");
            System.out.println("3. Tampilkan Total Potongan Platfrom Setehun ");
            System.out.println("4. Keluar Program");
            System.out.print("Masukkan pilihan (1-4): ");
            int pilihan = ns.nextInt();

            switch (pilihan) {
            case 1:
                System.out.println(" Masukkan Gaji Bersih : " );
                gajibersih=ns.nextDouble();
                System.out.print("biaya langganan aplikasi desain : ");
                langganan = ns.nextDouble();
                System.out.print("biaya internet : ");
                internet = ns.nextDouble();
                System.out.print("tarif per proyek : ");
                tarif = ns.nextDouble();
                System.out.print("bonus revisi : ");
                bonus = ns.nextDouble();

                
                double jumlah_pendapatan =  tarif + bonus + langganan + internet ;
                double hasil_potongan  = jumlah_pendapatan *0.12;
                double gaji_bersih = hasil_potongan - langganan - internet  + bonus ;

                System.out.print("Pendapatan bersih Per Bulan");
                System.out.print("gaji bersih : " + gaji_bersih);


                if (gajibersih < langganan+internet) {
                    System.out.print("pesan peringatan");
                }
                data_tersedia = true;
                break;
            
            case 2:
                if(data_tersedia= true){
                    System.out.print("data belum tersedia");
                }else {
                    System.out.print("gaji pertahun saya");
                    double gajitahun = gaji_Bulanan*12;
                }else (gajitahun < langganan+internet){
                    System.out.print("pesan peringatan")
                }
                break;
            case 3:
                System.out.print("")
                
        }
        }
        

    }
}
