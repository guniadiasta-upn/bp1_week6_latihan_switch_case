import java.util.Scanner;
public class week6_tugas_perulangan_warungplus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kode_menu=0, kode_daging, kode_lauk, jumlah_tusuk=0, jumlah_porsi=0, total_semua=0, status, ulang=1;
        double total_akhir=0, diskonmember=0, total_harga = 0; 

        do {
            while (ulang == 1) {
                System.out.println("Menu Utama");
                System.out.println("1. Sate");
                System.out.println("2. Pecel");
                System.out.println("3. Penyetan");
                System.out.print("masukan kode menu = ");
                kode_menu = sc.nextInt();

                switch (kode_menu) {
                    case 1:
                        System.out.println("Menu yang anda pilih adalah Sate");
                        System.out.println("Mau Daging apa?");
                        System.out.println("1. Ayam = 1.500/tusuk");
                        System.out.println("2. Kambing = 3.000/tusuk");
                        System.out.print("Nomor daging = ");
                        kode_daging = sc.nextInt();
                        System.out.print("Jumlah tusuk = ");
                        jumlah_tusuk = sc.nextInt();
                        if (kode_daging == 1) {
                            total_harga = 1500 * jumlah_tusuk;
                            total_semua += total_harga;
                            ulang = 0;
                        } else {
                            total_harga = 3000 * jumlah_tusuk;
                            total_semua += total_harga;
                            ulang = 0;
                        }
                        break;

                    case 2:
                        System.out.println("Menu yang anda pilih adalah Pecel");
                        System.out.println("Mau Lauk apa?");
                        System.out.println("1. Ayam = Rp13.000/porsi");
                        System.out.println("2. Empal = Rp15.000/porsi");
                        System.out.print("Nomor Lauk = ");
                        kode_lauk = sc.nextInt();
                        System.out.print("Jumlah porsi = ");
                        jumlah_porsi = sc.nextInt();
                        if (kode_lauk == 1) {
                            total_harga = 13000 * jumlah_porsi;
                            total_semua += total_harga;
                            ulang = 0;
                        } else {
                            total_harga = 15000 * jumlah_porsi;
                            total_semua += total_harga;
                            ulang = 0;
                        }
                        break;

                    case 3:
                        System.out.println("Menu yang anda pilih adalah Penyetan");
                        System.out.println("Mau Penyetan apa?");
                        System.out.println("1. Lauk tahu/tempe = Rp5.000/porsi");            
                        System.out.println("2. Lauk telur = Rp7.000/porsi");
                        System.out.println("3. Lauk ayam = Rp10.000/porsi");
                        System.out.print("Nomor Penyetan = ");
                        int kode_penyetan = sc.nextInt();
                        switch (kode_penyetan) {
                            case 1:
                                System.out.print("Jumlah porsi = ");
                                jumlah_porsi = sc.nextInt();
                                total_harga = 5000 * jumlah_porsi;
                                total_semua += total_harga;
                                ulang = 0;
                                break;

                            case 2:
                                System.out.print("Jumlah porsi = ");
                                jumlah_porsi = sc.nextInt();
                                total_harga = 7000 * jumlah_porsi;
                                total_semua += total_harga;
                                ulang = 0;
                                break;

                            case 3:
                                System.out.print("Jumlah porsi = ");
                                jumlah_porsi = sc.nextInt();
                                total_harga = 10000 * jumlah_porsi;
                                total_semua += total_harga;
                                ulang = 0;
                                break;
                        }
                        break;

                    default:
                        System.out.println("kode menu tidak ditemukan");
                }
            }

            System.out.println("ada tambahan lagi?");
            System.out.println("1. Ya\n0.Tidak");
            System.out.print("pilih = ");
            ulang = sc.nextInt();
        }
        while (ulang == 1);

        total_semua += total_harga;
        System.out.println("Total harga = Rp" + total_semua);

        if (kode_menu == 1 || kode_menu == 2 || kode_menu == 3 ) {
            System.out.println("Member?");
            System.out.println("1. Ya\n0.Bukan");
            System.out.print("pilih = ");
            status = sc.nextInt();

            if (status==1) {    
                boolean member=true;
                diskonmember = total_harga * 0.05;
                total_akhir = total_semua - diskonmember;
                System.out.println("Total akhir = Rp" + total_akhir);
            } else {
                System.out.println("Total akhir = Rp" + total_semua);
            }
        } else {
            System.out.println("Silahkan pilih menu ulang");
        }  
    }
}