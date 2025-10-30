import java.util.Scanner;

public class InputManagement {
    private static final Scanner scan = new Scanner(System.in);

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            String input = scan.nextLine();
            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Wrong input! Please try again.");
            }
        }

    }

    public static String readString(String message) {
            System.out.print(message);
            return  scan.nextLine().trim();
    }

    public static boolean readConfirmation(String message) {
        while (true) {
            System.out.print(message + " (Y/n): ");
            String input = scan.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes") || input.isEmpty()) {
                return true;
            }

            if (input.equals("n") || input.equals("no")) {
                return false;
            }

            System.out.println("Wrong input! Please try again.");

        }

    }



}
