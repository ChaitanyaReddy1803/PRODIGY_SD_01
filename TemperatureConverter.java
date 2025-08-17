import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter temperature value: ");
        double value = scanner.nextDouble();

        System.out.print("Enter unit (C/F/K): ");
        char unit = scanner.next().toUpperCase().charAt(0);

        switch (unit) {
            case 'C':
                double f = (value * 9 / 5) + 32;
                double k = value + 273.15;
                System.out.printf("%.2f Celsius = %.2f Fahrenheit, %.2f Kelvin%n", value, f, k);
                break;

            case 'F':
                double c = (value - 32) * 5 / 9;
                double k2 = c + 273.15;
                System.out.printf("%.2f Fahrenheit = %.2f Celsius, %.2f Kelvin%n", value, c, k2);
                break;

            case 'K':
                double c2 = value - 273.15;
                double f2 = (c2 * 9 / 5) + 32;
                System.out.printf("%.2f Kelvin = %.2f Celsius, %.2f Fahrenheit%n", value, c2, f2);
                break;

            default:
                System.out.println("Invalid unit! Please enter C, F, or K.");
        }

        scanner.close();
    }
}
