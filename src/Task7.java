import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter sentence: ");
        StringBuilder text = new StringBuilder(scanner.nextLine());

        // Looping backwards prevents skipping characters when indices shift left
        for (int i = text.length() - 1; i >= 0; i--) {
            if (text.charAt(i) == ' ') {
                text.deleteCharAt(i);
            }
        }

        System.out.println("Result: " + text.toString());

        scanner.close();
    }
}
