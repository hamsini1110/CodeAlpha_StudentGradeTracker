import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    private static final GradeTracker gradeTracker = new GradeTracker();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        boolean running = true;
        while (running) {
            printHeader();
            printMenu();

            int choice = readIntInRange("Enter your choice: ", 1, 5);
            System.out.println();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    displayClassSummary();
                    break;
                case 5:
                    running = false;
                    System.out.println("Thank you for using Student Grade Tracker. Goodbye!");
                    break;
                default:
                    break;
            }

            if (running) {
                pressEnterToContinue();
            }
        }

        scanner.close();
    }

    private static void printHeader() {
        System.out.println("========================================");
        System.out.println("       STUDENT GRADE TRACKER");
        System.out.println("========================================");
    }

    private static void printMenu() {
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Display Class Summary");
        System.out.println("5. Exit");
        System.out.println("----------------------------------------");
    }

    private static void addStudent() {
        System.out.println("Add Student");
        System.out.println("----------------------------------------");

        String studentId = readNonEmptyString("Enter Student ID: ");
        if (gradeTracker.containsStudentId(studentId)) {
            System.out.println("A student with this ID already exists. Duplicate IDs are not allowed.");
            return;
        }

        String studentName = readNonEmptyString("Enter Student Name: ");
        int subjectCount = readIntInRange("Enter Number of Subjects: ", 1, Integer.MAX_VALUE);

        ArrayList<Double> grades = new ArrayList<>();
        for (int subjectIndex = 1; subjectIndex <= subjectCount; subjectIndex++) {
            double mark = readDoubleInRange("Enter mark for subject " + subjectIndex + ": ", 0.0, 100.0);
            grades.add(mark);
        }

        Student student = new Student(studentId, studentName, grades);
        gradeTracker.addStudent(student);

        System.out.println("Student added successfully.");
        System.out.println("Average: " + formatDouble(student.calculateAverage()));
        System.out.println("Grade: " + student.getGradeCategory());
    }

    private static void viewAllStudents() {
        System.out.println("View All Students");
        System.out.println("----------------------------------------");

        if (gradeTracker.getTotalStudents() == 0) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-15s %-25s %-12s %-12s %-12s %-8s%n",
                "Student ID", "Student Name", "Average", "Highest", "Lowest", "Grade");
        System.out.println("--------------------------------------------------------------------------------");

        for (Student student : gradeTracker.getStudents()) {
            System.out.printf("%-15s %-25s %-12s %-12s %-12s %-8s%n",
                    student.getStudentId(),
                    truncate(student.getStudentName(), 24),
                    formatDouble(student.calculateAverage()),
                    formatDouble(student.getHighestScore()),
                    formatDouble(student.getLowestScore()),
                    student.getGradeCategory());
        }
    }

    private static void searchStudent() {
        System.out.println("Search Student");
        System.out.println("----------------------------------------");

        String studentId = readNonEmptyString("Enter Student ID to search: ");
        Student student = gradeTracker.findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Student Details");
        System.out.println("----------------------------------------");
        System.out.println("Student ID   : " + student.getStudentId());
        System.out.println("Student Name : " + student.getStudentName());
        System.out.println("Marks        :");

        ArrayList<Double> grades = student.getGrades();
        for (int i = 0; i < grades.size(); i++) {
            System.out.printf("  Subject %d : %s%n", i + 1, formatDouble(grades.get(i)));
        }

        System.out.println("Average      : " + formatDouble(student.calculateAverage()));
        System.out.println("Highest Score: " + formatDouble(student.getHighestScore()));
        System.out.println("Lowest Score : " + formatDouble(student.getLowestScore()));
        System.out.println("Grade        : " + student.getGradeCategory());
    }

    private static void displayClassSummary() {
        System.out.println("Class Summary");
        System.out.println("----------------------------------------");

        if (gradeTracker.getTotalStudents() == 0) {
            System.out.println("No students available to generate a summary.");
            return;
        }

        Student topStudent = gradeTracker.getStudentWithHighestAverage();
        Student lowStudent = gradeTracker.getStudentWithLowestAverage();

        System.out.println("Total Students                 : " + gradeTracker.getTotalStudents());
        System.out.println("Class Average                  : " + formatDouble(gradeTracker.getClassAverage()));
        System.out.println("Highest Individual Score       : " + formatDouble(gradeTracker.getHighestIndividualScore()));
        System.out.println("Lowest Individual Score        : " + formatDouble(gradeTracker.getLowestIndividualScore()));
        System.out.println("Student with Highest Average   : " + buildStudentSummary(topStudent));
        System.out.println("Student with Lowest Average    : " + buildStudentSummary(lowStudent));
    }

    private static String buildStudentSummary(Student student) {
        if (student == null) {
            return "N/A";
        }
        return student.getStudentName() + " (ID: " + student.getStudentId() + ", Avg: " + formatDouble(student.calculateAverage()) + ")";
    }

    private static String readNonEmptyString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Please try again.");
        }
    }

    private static int readIntInRange(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                }
                if (max == Integer.MAX_VALUE) {
                    System.out.println("Please enter a number greater than or equal to " + min + ".");
                } else {
                    System.out.println("Please enter a number between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException exception) {
                System.out.println("Invalid number. Please enter digits only.");
            }
        }
    }

    private static double readDoubleInRange(String prompt, double min, double max) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();

            try {
                double value = Double.parseDouble(input);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a value between " + formatDouble(min) + " and " + formatDouble(max) + ".");
            } catch (NumberFormatException exception) {
                System.out.println("Invalid mark. Please enter a numeric value.");
            }
        }
    }

    private static void pressEnterToContinue() {
        System.out.println();
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
        System.out.println();
    }

    private static String formatDouble(double value) {
        return String.format("%.2f", value);
    }

    private static String truncate(String text, int maxLength) {
        if (text == null || text.length() <= maxLength) {
            return text;
        }
        return text.substring(0, Math.max(0, maxLength - 3)) + "...";
    }
}