import java.util.Scanner;

public class Task6{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        if (n < 1) {
            System.out.println("Invalid number.");
        } else {
            StringBuilder sequence = new StringBuilder();

            for (int i = 1; i <= n; i++) {
                sequence.append(i);
                if (i < n) {
                    sequence.append(", ");
                }
            }

            System.out.println("Result: " + sequence.toString());
        }

        scanner.close();
    }
}