import java.util.Scanner;

public class PRODIGY_SD_01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature value: ");
        double value = scanner.nextDouble();

        System.out.print("Enter unit (C for Celsius, F for Fahrenheit, K for Kelvin): ");
        String unit = scanner.next().trim().toUpperCase();

        double celsius = 0, fahrenheit = 0, kelvin = 0;

        switch (unit) {
            case "C":
                celsius = value;
                fahrenheit = celsius * 9 / 5 + 32;
                kelvin = celsius + 273.15;
                break;
            case "F":
                fahrenheit = value;
                celsius = (fahrenheit - 32) * 5 / 9;
                kelvin = celsius + 273.15;
                break;
            case "K":
                kelvin = value;
                celsius = kelvin - 273.15;
                fahrenheit = celsius * 9 / 5 + 32;
                break;
            default:
                System.out.println("Invalid unit entered.");
                scanner.close();
                return;
        }

        System.out.printf("Celsius: %.2f°C\n", celsius);
        System.out.printf("Fahrenheit: %.2f°F\n", fahrenheit);
        System.out.printf("Kelvin: %.2fK\n", kelvin);

        scanner.close();
    }
}