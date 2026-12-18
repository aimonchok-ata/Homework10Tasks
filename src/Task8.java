import java.util.Scanner;

public class Task8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        StringBuilder text = new StringBuilder(scanner.nextLine());

        for (int i = 0; i < text.length(); i++) {
            char currentChar = text.charAt(i);
            if (currentChar >= '0' && currentChar <= '9') {
                text.setCharAt(i, '*');
            }
        }

        System.out.println("Result: " + text.toString());

        scanner.close();
    }
}