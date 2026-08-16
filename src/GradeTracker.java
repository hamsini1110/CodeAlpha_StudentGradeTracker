import java.util.ArrayList;

public class GradeTracker {
    private final ArrayList<Student> students;

    public GradeTracker() {
        this.students = new ArrayList<>();
    }

    public boolean addStudent(Student student) {
        if (student == null || containsStudentId(student.getStudentId())) {
            return false;
        }

        students.add(student);
        return true;
    }

    public boolean containsStudentId(String studentId) {
        return findStudentById(studentId) != null;
    }

    public Student findStudentById(String studentId) {
        if (studentId == null) {
            return null;
        }

        for (Student student : students) {
            if (student.getStudentId().equalsIgnoreCase(studentId.trim())) {
                return student;
            }
        }
        return null;
    }

    public ArrayList<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public int getTotalStudents() {
        return students.size();
    }

    public double getClassAverage() {
        double total = 0.0;
        int gradeCount = 0;

        for (Student student : students) {
            for (double grade : student.getGrades()) {
                total += grade;
                gradeCount++;
            }
        }

        if (gradeCount == 0) {
            return 0.0;
        }

        return total / gradeCount;
    }

    public double getHighestIndividualScore() {
        if (students.isEmpty()) {
            return 0.0;
        }

        double highest = students.get(0).getHighestScore();
        for (Student student : students) {
            double studentHighest = student.getHighestScore();
            if (studentHighest > highest) {
                highest = studentHighest;
            }
        }

        return highest;
    }

    public double getLowestIndividualScore() {
        if (students.isEmpty()) {
            return 0.0;
        }

        double lowest = students.get(0).getLowestScore();
        for (Student student : students) {
            double studentLowest = student.getLowestScore();
            if (studentLowest < lowest) {
                lowest = studentLowest;
            }
        }

        return lowest;
    }

    public Student getStudentWithHighestAverage() {
        if (students.isEmpty()) {
            return null;
        }

        Student bestStudent = students.get(0);
        for (Student student : students) {
            if (student.calculateAverage() > bestStudent.calculateAverage()) {
                bestStudent = student;
            }
        }
        return bestStudent;
    }

    public Student getStudentWithLowestAverage() {
        if (students.isEmpty()) {
            return null;
        }

        Student worstStudent = students.get(0);
        for (Student student : students) {
            if (student.calculateAverage() < worstStudent.calculateAverage()) {
                worstStudent = student;
            }
        }
        return worstStudent;
    }
}