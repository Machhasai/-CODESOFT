import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    // Simulated exchange rates (as if fetched from an API)
    // Rates are based against a hypothetical "Base Currency" (e.g., USD = 1.0)
    private static final Map<String, Double> EXCHANGE_RATES = new HashMap<>();

    static {
        // Exchange rates relative to a base (e.g., 1 unit of base currency)
        EXCHANGE_RATES.put("USD", 1.00);  // US Dollar
        EXCHANGE_RATES.put("EUR", 0.92);  // Euro
        EXCHANGE_RATES.put("GBP", 0.80);  // British Pound
        EXCHANGE_RATES.put("JPY", 155.00); // Japanese Yen
        EXCHANGE_RATES.put("INR", 83.50); // Indian Rupee
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- Currency Converter ---");

        // Display available currencies
        System.out.println("Available Currencies (Codes): " + EXCHANGE_RATES.keySet());

        try {
            // 1. Currency Selection: Choose base currency
            String baseCurrency = getCurrencyCode(scanner, "Enter the BASE currency code (e.g., USD):");
            
            // 2. Currency Selection: Choose target currency
            String targetCurrency = getCurrencyCode(scanner, "Enter the TARGET currency code (e.g., EUR):");

            // 3. Amount Input: Take input from the user for the amount
            double amount = getAmount(scanner, "Enter the amount to convert: ");

            // 4. Currency Conversion: Calculate the converted amount
            double convertedAmount = convertCurrency(baseCurrency, targetCurrency, amount);

            // 5. Display Result
            System.out.println("\n--- Conversion Result ---");
            System.out.printf("%.2f %s is equal to %.2f %s\n", amount, baseCurrency, convertedAmount, targetCurrency);

        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("An unexpected error occurred.");
        } finally {
            scanner.close();
        }
    }

    /**
     * Helper to get a valid currency code from the user.
     */
    private static String getCurrencyCode(Scanner scanner, String prompt) {
        String code;
        while (true) {
            System.out.println(prompt);
            code = scanner.next().toUpperCase();
            if (EXCHANGE_RATES.containsKey(code)) {
                return code;
            } else {
                System.out.println("Invalid currency code. Please choose from the available list.");
            }
        }
    }

    /**
     * Helper to get a valid positive amount from the user.
     */
    private static double getAmount(Scanner scanner, String prompt) {
        double amount = 0;
        while (true) {
            System.out.println(prompt);
            if (scanner.hasNextDouble()) {
                amount = scanner.nextDouble();
                if (amount >= 0) {
                    return amount;
                } else {
                    System.out.println("Amount cannot be negative. Please enter a positive value.");
                }
            } else {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.next(); // consume invalid input
            }
        }
    }

    /**
     * Simulates fetching and using the exchange rate to perform conversion.
     * In a real application, this would involve an HTTP request to a real API.
     * @param baseCurrency The starting currency code.
     * @param targetCurrency The currency code to convert to.
     * @param amount The amount to be converted.
     * @return The converted amount.
     */
    private static double convertCurrency(String baseCurrency, String targetCurrency, double amount) {
        // Fetch real-time exchange rates (simulated step) 
        Double baseRate = EXCHANGE_RATES.get(baseCurrency);
        Double targetRate = EXCHANGE_RATES.get(targetCurrency);

        if (baseRate == null || targetRate == null) {
            // Should not happen if getCurrencyCode validation is done correctly
            throw new IllegalArgumentException("One or both currency codes are invalid.");
        }

        // Calculation: Convert to the hypothetical base currency, then to the target currency.
        // Step 1: Convert base amount to the hypothetical base (e.g., USD/1.0)
        double amountInBase = amount / baseRate;

        // Step 2: Convert from hypothetical base to target currency
        return amountInBase * targetRate;
    }
}