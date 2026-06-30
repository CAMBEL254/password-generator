import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=========================================");
        System.out.println("       Secure Password Generator       ");
        System.out.println("=========================================");

        try {
            System.out.print("Enter desired password length: ");
            int length = Integer.parseInt(scanner.nextLine());

            System.out.print("Include uppercase letters? (y/n): ");
            boolean useUpper = scanner.nextLine().trim().equalsIgnoreCase("y");

            System.out.print("Include lowercase letters? (y/n): ");
            boolean useLower = scanner.nextLine().trim().equalsIgnoreCase("y");

            System.out.print("Include numbers? (y/n): ");
            boolean useNumbers = scanner.nextLine().trim().equalsIgnoreCase("y");

            System.out.print("Include symbols? (y/n): ");
            boolean useSymbols = scanner.nextLine().trim().equalsIgnoreCase("y");

            PasswordGenerator generator = new PasswordGenerator(useLower, useUpper, useNumbers, useSymbols);
            
            String generatedPassword = generator.generatePassword(length);
            
            System.out.println("\n-----------------------------------------");
            System.out.println("Your Secure Password: " + generatedPassword);
            System.out.println("-----------------------------------------");
            
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter a valid number for the length.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Stay safe online!");
        }
    }
}
