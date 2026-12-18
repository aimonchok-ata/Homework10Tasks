import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int StudentCount = 3;
        String[] names = new String[StudentCount];
        int[] ages = new int[StudentCount];
        int[] grades = new int[StudentCount];

        for (int i = 0; i < StudentCount; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---");

            System.out.print("Enter name: ");
            names[i] = scanner.nextLine();

            System.out.print("Enter age: ");
            ages[i] = scanner.nextInt();

            int grade;
            do {
                System.out.print("Enter grade (0-100): ");
                grade = scanner.nextInt();
                if (grade < 0 || grade > 100) {
                    System.out.println("Invalid grade. Please enter a value between 0 and 100.");
                }
            } while (grade < 0 || grade > 100);
            grades[i] = grade;

            scanner.nextLine(); // Consume leftover newline
        }

        int totalGrade = 0;
        StringBuilder report = new StringBuilder();
        report.append("\n===== STUDENT REPORT =====\n");

        for (int i = 0; i < StudentCount; i++) {
            report.append(i + 1)
                    .append(". ")
                    .append(names[i])
                    .append(" | Age: ")
                    .append(ages[i])
                    .append(" | Grade: ")
                    .append(grades[i])
                    .append("\n");
            totalGrade += grades[i];
        }

        double average = (double) totalGrade / StudentCount;
        report.append("\nAverage grade: ")
                .append(String.format("%.2f", average));

        String finalReport = report.toString();
        System.out.println(finalReport);

        scanner.close();
    }
}