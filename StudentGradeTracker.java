
    import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private String name;
    private double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public double getMarks() {
        return marks;
    }

    public String getGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 80) return "B";
        else if (marks >= 70) return "C";
        else if (marks >= 60) return "D";
        else return "F";
    }
}

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Show Statistics");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    showStatistics();
                    break;
                case 4:
                    System.out.println("Exiting Program...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }

    public static void addStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        double marks;

        while (true) {
            System.out.print("Enter Marks (0-100): ");
            marks = sc.nextDouble();

            if (marks >= 0 && marks <= 100)
                break;

            System.out.println("Invalid Marks! Enter between 0 and 100.");
        }

        sc.nextLine();

        students.add(new Student(name, marks));
        System.out.println("Student Added Successfully!");
    }

    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n-----------------------------------------");
        System.out.printf("%-15s %-10s %-10s%n",
                "Name", "Marks", "Grade");
        System.out.println("-----------------------------------------");

        for (Student s : students) {
            System.out.printf("%-15s %-10.2f %-10s%n",
                    s.getName(),
                    s.getMarks(),
                    s.getGrade());
        }
    }

    public static void showStatistics() {

        if (students.isEmpty()) {
            System.out.println("No data available.");
            return;
        }

        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();

        for (Student s : students) {

            total += s.getMarks();

            if (s.getMarks() > highest)
                highest = s.getMarks();

            if (s.getMarks() < lowest)
                lowest = s.getMarks();
        }

        double average = total / students.size();

        System.out.println("\n===== STATISTICS =====");
        System.out.printf("Average Marks : %.2f%n", average);
        System.out.printf("Highest Marks : %.2f%n", highest);
        System.out.printf("Lowest Marks  : %.2f%n", lowest);
    }
}

