import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentManager manager = new StudentManager();

    public static void main(String[] args) {
        int choice;

        System.out.println("==================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        do {
            showMenu();
            choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    manager.displayStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    manager.sortByMarksDescending();
                    System.out.println("Students sorted by marks (highest to lowest).");
                    manager.displayStudents();
                    break;
                case 6:
                    showTopper();
                    break;
                case 7:
                    System.out.println("Thank you for using the Student Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please select 1 to 7.");
            }
        } while (choice != 7);

        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n------------- MENU -------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Delete Student by ID");
        System.out.println("5. Sort Students by Marks");
        System.out.println("6. Find Topper");
        System.out.println("7. Exit");
        System.out.println("--------------------------------");
    }

    private static void addStudent() {
        int id = readInt("Enter student ID: ");
        if (id <= 0) {
            System.out.println("ID must be a positive number.");
            return;
        }

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        double marks = readDouble("Enter marks (0-100): ");
        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        boolean added = manager.addStudent(new Student(id, name, marks));
        if (added) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("A student with this ID already exists.");
        }
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID to search: ");
        manager.displayStudent(manager.findStudent(id));
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        if (manager.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found. Nothing was deleted.");
        }
    }

    private static void showTopper() {
        Student topper = manager.findTopper();
        if (topper == null) {
            System.out.println("No student records available.");
        } else {
            System.out.println("Topper:");
            manager.displayStudent(topper);
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
