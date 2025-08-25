import java.util.Scanner;
public class ASCIIDemo {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("=== ASCII Codes and Character Conversion ===");

            // Single character to ASCII
            System.out.print("Enter a character: ");
            char ch = sc.next().charAt(0);
            int asciiValue = (int) ch;
            System.out.println("ASCII value of '" + ch + "' is: " + asciiValue);

            // ASCII to character
            System.out.print("Enter an ASCII value (0–127): ");
            int num = sc.nextInt();
            char convertedChar = (char) num;
            System.out.println("Character for ASCII " + num + " is: " + convertedChar);

            // Character arithmetic
            System.out.println("Next character after '" + ch + "' is: " + (char)(ch + 1));
            System.out.println("Previous character before '" + ch + "' is: " + (char)(ch - 1));

            // String to ASCII values
            sc.nextLine(); // clear buffer
            System.out.print("Enter a string: ");
            String text = sc.nextLine();
            System.out.println("ASCII values of each character:");
            for (int i = 0; i < text.length(); i++) {
                System.out.println(text.charAt(i) + " -> " + (int)text.charAt(i));
            }

            sc.close();
        }
    }


