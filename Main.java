import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GradeTracker tracker = new GradeTracker();
        int choice = 0;

        System.out.println("Welcome to Student Grade Tracker!");

        while (choice != 3) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add a student and grade");
            System.out.println("2. Display summary report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number (1-3).");
                scanner.next();
                continue;
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter grade (0 - 100): ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid grade. Please enter a number.");
                        scanner.next();
                        break;
                    }
                    double grade = scanner.nextDouble();
                    scanner.nextLine();

                    if (grade < 0 || grade > 100) {
                        System.out.println("Grade must be between 0 and 100.");
                    } else {
                        tracker.addStudent(name, grade);
                        System.out.println("Student added successfully!");
                    }
                    break;

                case 2:
                    tracker.displaySummaryReport();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Please choose a valid option (1-3).");
            }
        }

        scanner.close();
    }
}