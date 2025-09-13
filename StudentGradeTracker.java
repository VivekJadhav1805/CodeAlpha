import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("===== Student Grade Tracker =====");
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();  // consume newline

        // Input student details
        for (int i = 0; i < n; i++) {
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter grade for " + name + ": ");
            int grade = sc.nextInt();
            sc.nextLine(); // consume newline

            students.add(new Student(name, grade));
        }

        // Calculate average, highest, lowest
        if (students.size() > 0) {
            int total = 0;
            int highest = Integer.MIN_VALUE;
            int lowest = Integer.MAX_VALUE;
            String topStudent = "";
            String lowStudent = "";

            for (Student s : students) {
                total += s.grade;

                if (s.grade > highest) {
                    highest = s.grade;
                    topStudent = s.name;
                }

                if (s.grade < lowest) {
                    lowest = s.grade;
                    lowStudent = s.name;
                }
            }

            double average = (double) total / students.size();

            // Display summary report
            System.out.println("\n===== Student Report =====");
            for (Student s : students) {
                System.out.println(s.name + " - Grade: " + s.grade);
            }

            System.out.println("\nClass Average: " + average);
            System.out.println("Highest Grade: " + highest + " (by " + topStudent + ")");
            System.out.println("Lowest Grade: " + lowest + " (by " + lowStudent + ")");
        } else {
            System.out.println("No student data available.");
        }

        sc.close();
    }
}
