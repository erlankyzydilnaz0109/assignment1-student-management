public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[5];
        students[0] = new Student("Aruzhan Sadykova", "S001", "Computer Science");
        students[1] = new Student("Daniyar Akhmetov", "S002", "Software Engineering");
        students[2] = new Student("Madina Omarova", "S003", "Information Systems");
        students[3] = new Student("Nursultan Bekov", "S004", "Cybersecurity");
        students[4] = new Student("Aigerim Tulegenova", "S005", "Data Science");

        double[] gpas = {3.80, 3.20, 3.95, 2.90, 3.50};
        int[] credits = {90, 120, 75, 60, 105};

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(gpas[i]);
            students[i].addCredits(credits[i]);
        }

        System.out.println("=== All Students ===");
        for (Student s : students) {
            System.out.println(s);
        }
        Course course = new Course("Object-Oriented Programming", "Dr. Smith", students.length);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== Course Summary ===");
        System.out.println(course);
        System.out.printf("Average GPA: %.2f%n", course.courseAverageGPA());
        System.out.println("Highest credit student: " + course.highestCreditStudent().getName());

        System.out.println("\n=== Array Processing ===");
        System.out.println("Top GPA student: " + getTopStudent(students).getName());
        System.out.println("Honors students: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));

        System.out.println("\n=== Error Handling ===");
        try {
            students[0].updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            course.addStudent(students[0], 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }
}

