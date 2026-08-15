import java.util.Scanner;

public class Q4_NumberFormatException {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number as string: ");
        String input = scanner.nextLine();

        try {
            int number = Integer.parseInt(input);
            System.out.println("Successfully converted to integer: " + number);
        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid number format. Cannot convert string to integer.");
        } finally {
            System.out.println("Conversion operation is complete.");
            scanner.close();
        }
    }
}
