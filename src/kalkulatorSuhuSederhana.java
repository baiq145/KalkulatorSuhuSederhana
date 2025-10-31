import java.util.Scanner;
public class kalkulatorSuhuSederhana {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double suhuAwal, hasil = 0;
        int pilihan;

        System.out.println("=== Kalkulator Suhu Sederhana ===");
        System.out.println("Pilih jenis konversi suhu:");
        System.out.println("1. Celsius ke Fahrenheit");
        System.out.println("2. Celsius ke Kelvin");
        System.out.println("3. Fahrenheit ke Celsius");
        System.out.println("4. Fahrenheit ke Kelvin");
        System.out.println("5. Kelvin ke Celsius");
        System.out.println("6. Kelvin ke Fahrenheit");
        System.out.print("Masukkan pilihan (1-6): ");
        pilihan = input.nextInt();

        System.out.print("Masukkan nilai suhu: ");
        suhuAwal = input.nextDouble();

        switch (pilihan) {
            case 1:
                hasil = (suhuAwal * 9 / 5) + 32;
                System.out.println(suhuAwal + "°C = " + hasil + "°F");
                break;
            case 2:
                hasil = suhuAwal + 273.15;
                System.out.println(suhuAwal + "°C = " + hasil + "K");
                break;
            case 3:
                hasil = (suhuAwal - 32) * 5 / 9;
                System.out.println(suhuAwal + "°F = " + hasil + "°C");
                break;
            case 4:
                hasil = (suhuAwal - 32) * 5 / 9 + 273.15;
                System.out.println(suhuAwal + "°F = " + hasil + "K");
                break;
            case 5:
                hasil = suhuAwal - 273.15;
                System.out.println(suhuAwal + "K = " + hasil + "°C");
                break;
            case 6:
                hasil = (suhuAwal - 273.15) * 9 / 5 + 32;
                System.out.println(suhuAwal + "K = " + hasil + "°F");
                break;
            default:
                System.out.println("Pilihan tidak valid!");
                break;
        }

        input.close();
    }
}
