import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter word: ");
        String originalWord = scanner.nextLine();

        StringBuilder reversed = new StringBuilder(originalWord);
        reversed.reverse();

        System.out.println("Original: " + originalWord);
        System.out.println("Reversed: " + reversed.toString());

        scanner.close();
    }
}