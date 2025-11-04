import java.util.Scanner;

public class SoalUklSedangNo2 {
    public static void main(String[] args) {
    Scanner input=new Scanner(System.in);
    System.out.println("Penghitung Volume Tabung");
    System.out.println("Masukkan Jari-Jari Tabung");
    Double Jarijari = input.nextDouble();
    System.out.println("Masukkan Tinggi");
    Double Tinggi = input.nextDouble();
    Double Perkalian=(314*Jarijari*Jarijari*Tinggi/100);
    System.out.println("Volume:"+Perkalian);
    }
}
