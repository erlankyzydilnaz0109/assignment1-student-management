public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive");
        }
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new Student[size];
    }

    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        students[index] = s;
    }

    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                sum += students[i].getGpa();
                count++;
            }
        }
        if (count == 0) {
            return 0.0;
        }
        return sum / count;
    }

    public Student highestCreditStudent() {
        Student best = null;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                if (best == null || students[i].getCredits() > best.getCredits()) {
                    best = students[i];
                }
            }
        }
        return best;
    }

    @Override
    public String toString() {
        String result = "Course: " + courseName + " | Instructor: " + instructor;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                result += "\n  - " + students[i];
            }
        }
        return result;
    }
}