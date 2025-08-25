import java.util.Scanner;

public class StringManipulationUtility {

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("=== String Manipulation Utility ===");
            System.out.print("Enter a sentence: ");
            String input = sc.nextLine();

            System.out.println("\n--- Results ---");

            // Original
            System.out.println("Original Text: " + input);

            // Length
            System.out.println("Length: " + input.length());

            // Trimmed
            System.out.println("Trimmed: " + input.trim());

            // First and Last Character
            if (input.length() > 0) {
                System.out.println("First Character: " + input.charAt(0));
                System.out.println("Last Character: " + input.charAt(input.length() - 1));
            }

            // Substring (first 5 chars if possible)
            if (input.length() >= 5) {
                System.out.println("Substring (0-5): " + input.substring(0, 5));
            }

            // Uppercase and Lowercase
            System.out.println("Uppercase: " + input.toUpperCase());
            System.out.println("Lowercase: " + input.toLowerCase());

            // Replace spaces with dashes
            System.out.println("Replaced spaces with '-': " + input.replace(" ", "-"));

            // Check for a keyword
            System.out.print("Enter a word to search: ");
            String word = sc.nextLine();
            if (input.contains(word)) {
                System.out.println("The word '" + word + "' is found at index: " + input.indexOf(word));
            } else {
                System.out.println("The word '" + word + "' is not found.");
            }

            // Vowel Count
            System.out.println("Number of vowels: " + countVowels(input));

            // Find occurrences of a character
            System.out.print("Enter a character to find: ");
            char target = sc.next().charAt(0);
            System.out.print("Occurrences of '" + target + "' at positions: ");
            findAllOccurrences(input, target);

            sc.close();
        }

        public static int countVowels(String text) {
            int count = 0;
            text = text.toLowerCase();
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                if ("aeiou".indexOf(ch) != -1) {
                    count++;
                }
            }
            return count;
        }

        public static void findAllOccurrences(String text, char target) {
            for (int i = 0; i < text.length(); i++) {
                if (text.charAt(i) == target) {
                    System.out.print(i + " ");
                }
            }
            System.out.println();
        }
    }


