import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private final ArrayList<Student> students = new ArrayList<>();

    // Adds a student if the ID is not already present.
    public boolean addStudent(Student student) {
        if (findStudent(student.getId()) != null) {
            return false;
        }
        students.add(student);
        return true;
    }

    // Displays all student records.
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        printTableHeader();
        for (Student student : students) {
            student.display();
        }
    }

    // Linear Search: checks each student until the ID is found.
    public Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean deleteStudent(int id) {
        Student student = findStudent(id);
        if (student == null) {
            return false;
        }
        students.remove(student);
        return true;
    }

    // Bubble Sort: sorts student records by marks in descending order.
    public void sortByMarksDescending() {
        for (int i = 0; i < students.size() - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < students.size() - i - 1; j++) {
                if (students.get(j).getMarks() < students.get(j + 1).getMarks()) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                    swapped = true;
                }
            }

            // If no swaps happened, the list is already sorted.
            if (!swapped) {
                break;
            }
        }
    }

    public Student findTopper() {
        if (students.isEmpty()) {
            return null;
        }

        Student topper = students.get(0);
        for (Student student : students) {
            if (student.getMarks() > topper.getMarks()) {
                topper = student;
            }
        }
        return topper;
    }

    public int getStudentCount() {
        return students.size();
    }

    private void printTableHeader() {
        System.out.printf("%-10s %-20s %-10s%n", "ID", "NAME", "MARKS");
        System.out.println("------------------------------------------");
    }

    public void displayStudent(Student student) {
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        printTableHeader();
        student.display();
    }
}
