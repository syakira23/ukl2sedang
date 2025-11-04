import java.util.Scanner;

public class VolumeTabungukl4 {
    // Fungsi menghitung volume tabung
    static double hitungVolume(double jariJari, double tinggi) {
        return 3.14 * jariJari * jariJari * tinggi;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jari-jari tabung (cm): ");
        double r = input.nextDouble();

        System.out.print("Masukkan tinggi tabung (cm): ");
        double t = input.nextDouble();

        double volume = hitungVolume(r, t);

        System.out.println("Volume tabung adalah: " + volume + " cm³");

        input.close();
    }
}