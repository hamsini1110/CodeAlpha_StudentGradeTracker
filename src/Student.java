import java.util.ArrayList;

public class Student {
    private final String studentId;
    private final String studentName;
    private final ArrayList<Double> grades;

    public Student(String studentId, String studentName, ArrayList<Double> grades) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.grades = new ArrayList<>();

        if (grades != null) {
            this.grades.addAll(grades);
        }
    }

    public String getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public ArrayList<Double> getGrades() {
        return new ArrayList<>(grades);
    }

    public void addGrade(double grade) {
        grades.add(grade);
    }

    public double calculateAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        double total = 0.0;
        for (double grade : grades) {
            total += grade;
        }
        return total / grades.size();
    }

    public double getHighestScore() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        double highest = grades.get(0);
        for (double grade : grades) {
            if (grade > highest) {
                highest = grade;
            }
        }
        return highest;
    }

    public double getLowestScore() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        double lowest = grades.get(0);
        for (double grade : grades) {
            if (grade < lowest) {
                lowest = grade;
            }
        }
        return lowest;
    }

    public String getGradeCategory() {
        double average = calculateAverage();

        if (average >= 90.0) {
            return "A";
        } else if (average >= 80.0) {
            return "B";
        } else if (average >= 70.0) {
            return "C";
        } else if (average >= 60.0) {
            return "D";
        }
        return "F";
    }
}