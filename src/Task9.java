import java.util.Scanner;

public class Task9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder document = new StringBuilder("Hello");
        int choice;

        do {
            System.out.println("\n===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // Consume leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Enter text to append: ");
                    String textToAppend = scanner.nextLine();
                    document.append(textToAppend);
                    System.out.println("Updated text: " + document.toString());
                    break;

                case 2:
                    System.out.print("Enter position (0 to " + document.length() + "): ");
                    int insertIndex = scanner.nextInt();
                    scanner.nextLine(); // Consume leftover newline

                    if (insertIndex >= 0 && insertIndex <= document.length()) {
                        System.out.print("Enter text to insert: ");
                        String textToInsert = scanner.nextLine();
                        document.insert(insertIndex, textToInsert);
                        System.out.println("Updated text: " + document.toString());
                    } else {
                        System.out.println("Invalid index. Must be between 0 and " + document.length() + ".");
                    }
                    break;

                case 3:
                    if (document.length() == 0) {
                        System.out.println("Text is empty. Nothing to delete.");
                    } else {
                        System.out.print("Enter index to delete (0 to " + (document.length() - 1) + "): ");
                        int deleteIndex = scanner.nextInt();
                        scanner.nextLine();

                        if (deleteIndex >= 0 && deleteIndex < document.length()) {
                            document.deleteCharAt(deleteIndex);
                            System.out.println("Updated text: " + document.toString());
                        } else {
                            System.out.println("Invalid index. Must be between 0 and " + (document.length() - 1) + ".");
                        }
                    }
                    break;

                case 4:
                    document.reverse();
                    System.out.println("Reversed text: " + document.toString());
                    break;

                case 5:
                    System.out.println("Current text: " + document.toString());
                    break;

                case 6:
                    System.out.println("Exiting text editor. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1 to 6.");
            }
        } while (choice != 6);

        scanner.close();
    }
}