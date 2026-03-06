///import scanner class to read user input from the console
import java.util.Scanner;

    /**
     * Temperature Converter Program
     * This program converts temperatures between Fahrenheit (°F) and Celsius (°C).
     * It uses two separate methods for each conversion and takes user input in the main method.
     *
     * Features:
     * - Fahrenheit to Celsius conversion
     * - Celsius to Fahrenheit conversion
     * - User-friendly console input and formatted output
     */
    public class Tempertureconverter {
        /**
         * converts a temperature from Fahrenheit to Celsius.
         * Formuler: °C = (°F - 32) × 5 / 9
         * The temperature in Fahrenheit to convert into Celsius
         * return The equivalent temperature in Celsius
         */

        public static double fahrenheitTOCelsius(double fahrenheit){
            // Subtract 32 from Fahrenheit value(freezing point adjustment).
           // Then multiply by 5/9 to scale to Celsius.
            return (fahrenheit - 32) * 5 / 9;
        }
        /**
        * Converts a temperature from Celsius to Fahrenheit.
         * Formula: °F = (°C × 9 / 5) + 32
         * The temperature in Celsius to convert into Fahrenheit
         * return The equivalent temperature in Fahrenheit
         **/
        public static double celsiusToFahrenheit(double celsius) {
            // Multiply Celsius by 9/5 to scale to Fahrenheit
            // Then add 32 (Fahrenheit freezing point offset)
            return (celsius * 9 / 5) + 32;
        }
       /**
        * Main method - program entry point
        * Handles user interaction: gets input, calls conversion methods, and displays results.
        */

       public static void main(String[] args) {
           // Create Scanner object to read input from the keyboard
           Scanner scanner = new Scanner(System.in);

           // Display program title/header
           System.out.println("Temperature Converter (°F ↔ °C)\n");

           // ----------------[ Fahrenheit to Celsius Section ]----------------
           System.out.print("Enter temperature in Fahrenheit (°F): ");

           // Read the Fahrenheit value entered by the user
           double fahrenheit = scanner.nextDouble();

           // Call the conversion method and store result
           double celsiusResult =  fahrenheitTOCelsius(fahrenheit);

           // Display formatted result (1 decimal place for readability)
           System.out.printf("%.1f°F is equal to %.1f°C%n", fahrenheit, celsiusResult);


           // ---------------- Celsius to Fahrenheit Section ----------------
           System.out.print("\nEnter temperature in Celsius (°C): ");

           // Read the Celsius value entered by the user
           double celsius = scanner.nextDouble();

           // Call the conversion method and store result
           double fahrenheitResult = celsiusToFahrenheit(celsius);

           // Display formatted result (1 decimal place)
           System.out.printf("%.1f°C is equal to %.1f°F%n", celsius, fahrenheitResult);


           // Good practice: close the scanner to free resources
           scanner.close();

           // Optional: friendly ending message
           System.out.println("\nThank you for using the Temperature Converter!");
       }
    }




