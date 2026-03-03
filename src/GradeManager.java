import java.util.ArrayList;
import java.util.Scanner;

public class GradeManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        
        System.out.println("=== Student Grade Management System ===");
        
        while (true) {
            System.out.print("Enter student name (or type 'done' to finish): ");
            String name = scanner.nextLine();
            if (name.equalsIgnoreCase("done")) break;

            System.out.print("Enter grade for " + name + ": ");
            double grade = Double.parseDouble(scanner.nextLine());
            
            students.add(new Student(name, grade));
        }

        if (students.isEmpty()) {
            System.out.println("No data entered.");
            return;
        }

        displayReport(students);
    }

    public static void displayReport(ArrayList<Student> students) {
        double total = 0;
        Student highest = students.get(0);
        Student lowest = students.get(0);

        System.out.println("\n--- Summary Report ---");
        System.out.printf("%-15s | %-10s%n", "Name", "Grade");
        System.out.println("---------------------------");

        for (Student s : students) {
            System.out.printf("%-15s | %-10.2f%n", s.name, s.grade);
            total += s.grade;

            if (s.grade > highest.grade) highest = s;
            if (s.grade < lowest.grade) lowest = s;
        }

        double average = total / students.size();

        System.out.println("---------------------------");
        System.out.printf("Average Score: %.2f%n", average);
        System.out.println("Highest Score: " + highest.grade + " (" + highest.name + ")");
        System.out.println("Lowest Score:  " + lowest.grade + " (" + lowest.name + ")");
    }
}