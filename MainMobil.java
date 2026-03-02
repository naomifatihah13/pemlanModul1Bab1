/*
Nama: Naomi Anamika Fatihah
NIM: 255150701111006
Kelas: Teknologi Informasi A
 */

import java.util.Scanner;

public class MainMobil {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===============================");
        System.out.println("PENDATAAN MOBIL (CERITANYA)");
        System.out.println("===============================");

        //instan objek bernama m1
        Mobil m1 = new Mobil();

        System.out.print("Masukkan manufaktur mobil anda: ");
        String manufaktur = input.nextLine();
        m1.setManufaktur(manufaktur);

        System.out.print("Masukkan nomor plat mobil anda: ");
        String noPlat = input.nextLine();
        m1.setNoPlat(noPlat);

        System.out.print("Masukkan warna mobil anda: ");
        String warna = input.nextLine();
        m1.setWarna(warna);

        System.out.print("Masukkan kecepatan mobil anda (km/jam): ");
        int kecepatan = input.nextInt();
        m1.setKecepatan(kecepatan);

        System.out.print("Masukkan waktu tempuh mobil anda (jam): ");
        double waktu = input.nextDouble();
        m1.setWaktu(waktu);

        System.out.println("===============================");

        m1.displayMessage();

        input.close();
    }
}