import java.util.Scanner;

class ConverterEngine {

    private static final double USD = 1.0;
    private static final double INR = 83.0;
    private static final double EUR = 0.92;
    private static final double GBP = 0.78;

    private static int conversionCount = 0;

    public static double convert(double amount, String from, String to) {

        double amountInUSD = 0;

        switch (from.toUpperCase()) {
            case "USD":
                amountInUSD = amount;
                break;
            case "INR":
                amountInUSD = amount / INR;
                break;
            case "EUR":
                amountInUSD = amount / EUR;
                break;
            case "GBP":
                amountInUSD = amount / GBP;
                break;
            default:
                return -1;
        }

        conversionCount++;

        switch (to.toUpperCase()) {
            case "USD":
                return amountInUSD;
            case "INR":
                return amountInUSD * INR;
            case "EUR":
                return amountInUSD * EUR;
            case "GBP":
                return amountInUSD * GBP;
            default:
                return -1;
        }
    }

    public static int getConversionCount() {
        return conversionCount;
    }
}

public class GlobalCurrencyConverter{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String choice;

        System.out.println("====================================");
        System.out.println("     GLOBAL CURRENCY CONVERTER");
        System.out.println("====================================");

        do {

            System.out.println("\nSupported Currencies:");
            System.out.println("USD  INR  EUR  GBP");

            System.out.print("\nFrom Currency: ");
            String from = sc.next();

            System.out.print("To Currency: ");
            String to = sc.next();

            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();

            double result = ConverterEngine.convert(amount, from, to);

            if (result == -1) {
                System.out.println("Invalid Currency Entered!");
            } else {
                System.out.printf("Converted Amount: %.2f %s%n", result, to.toUpperCase());
            }

            System.out.print("\nPerform another conversion? (yes/no): ");
            choice = sc.next();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("\nTotal Conversions: "
                + ConverterEngine.getConversionCount());

        System.out.println("Thank You!");

        sc.close();
    }
}