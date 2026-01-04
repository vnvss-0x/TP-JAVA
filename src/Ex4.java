import java.util.Scanner;

public class Ex4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a line of text (max 100 characters): ");
        String ch = scanner.nextLine();

        int[] nb_occurrences = new int[26];

        String upperCh = ch.toUpperCase();

        for (int i = 0; i < upperCh.length(); i++) {
            char c = upperCh.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                int index = c - 'A';
                nb_occurrences[index]++;
            }
        }

        System.out.println("The string \"" + ch + "\" contains:");
        for (int i = 0; i < nb_occurrences.length; i++) {
            if (nb_occurrences[i] > 0) {
                char letter = (char) ('A' + i);
                System.out.println(nb_occurrences[i] + " occurrence of the letter '" + letter + "'");
            }
        }

        scanner.close();
    }
}