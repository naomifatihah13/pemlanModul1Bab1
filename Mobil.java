public class Mobil {
    private String noPlat;
    private String warna;
    private String manufaktur;
    private double kecepatan;
    private double waktu;

    public void setNoPlat(String s) {
        noPlat = s;
    }

    public void setWarna(String s) {
        warna = s;
    }

    public void setManufaktur(String s) {
        manufaktur = s;
    }

    public void setKecepatan(int i) {
        kecepatan = ubahKecepatan(i);
    }

    public void setWaktu(double d) {
        waktu = ubahSekon(d);
    }

    private double ubahSekon(double jam) {
        return jam * 3600;
    }

    private double ubahKecepatan(double kmh) {
        return kmh * 1000 / 3600;
    }

    private double hitungJarak() {
        return kecepatan * waktu;
    }

    public void displayMessage() {
        double jarakM = hitungJarak();
        double jarakKm = jarakM / 1000;

        System.out.println("Merk mobil: " + manufaktur);
        System.out.println("Nomor plat: " + noPlat);
        System.out.println("Warna: " + warna);
        System.out.println("Kecepatan: " + kecepatan + " m/s");
        System.out.println("Jarak tempuh: " + jarakKm + " km");
        System.out.println("Waktu tempuh: " + waktu + " sekon");
    }
}