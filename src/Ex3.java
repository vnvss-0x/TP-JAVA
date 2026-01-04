import java.util.Scanner;

public class Ex3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String currentString = "";
        int choice;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Enter a string");
            System.out.println("2. Display the string");
            System.out.println("3. Reverse the string");
            System.out.println("4. Number of words");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter your character string: ");
                    currentString = scanner.nextLine();
                    break;

                case 2:
                    if (currentString.isEmpty()) {
                        System.out.println("No string has been entered yet.");
                    } else {
                        System.out.println("Current string: " + currentString);
                    }
                    break;

                case 3:
                    String reversed = new StringBuilder(currentString).reverse().toString();
                    System.out.println("Reversed string: " + reversed);
                    break;

                case 4:
                    if (currentString.trim().isEmpty()) {
                        System.out.println("Number of words: 0");
                    } else {
                        String[] words = currentString.trim().split("\\s+");
                        System.out.println("Number of words: " + words.length);
                    }
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            if (choice != 0) {
                System.out.println("\nPress Enter to return to the menu...");
                scanner.nextLine();
            }

        } while (choice != 0);

        scanner.close();
    }
}