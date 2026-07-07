import java.util.ArrayList;
import java.util.Scanner;


class Student {
    private String name;
    private double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public double getGrade() {
        return grade;
    }
}

public class GradeTracker {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        System.out.println("=== Welcome to the Student Grade Tracker ===");

        do {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Add Student and Grade");
            System.out.println("2. Display Summary Report");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            
            
            while (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number between 1 and 3.");
                scanner.next();
                System.out.print("Enter your choice: ");
            }
            choice = scanner.nextInt();
            scanner.nextLine(); 

            switch (choice) {
                case 1:
                    
                    System.out.print("Enter student name: ");
                    String name = scanner.nextLine().trim();
                    
                    double grade = -1;
                    while (grade < 0 || grade > 100) {
                        System.out.print("Enter grade (0 - 100): ");
                        if (scanner.hasNextDouble()) {
                            grade = scanner.nextDouble();
                            if (grade < 0 || grade > 100) {
                                System.out.println("Grade must be between 0 and 100.");
                            }
                        } else {
                            System.out.println("Invalid input. Please enter a valid number.");
                            scanner.next();
                        }
                    }
                    scanner.nextLine(); 

                    students.add(new Student(name, grade));
                    System.out.println("Successfully added " + name + "!");
                    break;

                case 2:
                    
                    displaySummary(students);
                    break;

                case 3:
                    System.out.println("Exiting the application. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }
        } while (choice != 3);

        scanner.close();
    }

    
    private static void displaySummary(ArrayList<Student> students) {
        if (students.isEmpty()) {
            System.out.println("\nNo data available. Please add student grades first.");
            return;
        }

        double total = 0;
        double highest = students.get(0).getGrade();
        double lowest = students.get(0).getGrade();
        
        String highestStudent = students.get(0).getName();
        String lowestStudent = students.get(0).getName();

        System.out.println("\n==================================");
        System.out.println("         STUDENT REPORT            ");
        System.out.println("==================================");
        System.out.printf("%-20s | %-10s\n", "Student Name", "Grade");
        System.out.println("----------------------------------");

        for (Student s : students) {
            double currentGrade = s.getGrade();
            total += currentGrade;

            
            System.out.printf("%-20s | %-10.2f\n", s.getName(), currentGrade);

            
            if (currentGrade > highest) {
                highest = currentGrade;
                highestStudent = s.getName();
            }

        
            if (currentGrade < lowest) {
                lowest = currentGrade;
                lowestStudent = s.getName();
            }
        }

        double average = total / students.size();

        System.out.println("----------------------------------");
        System.out.printf("Total Students : %d\n", students.size());
        System.out.printf("Average Score  : %.2f\n", average);
        System.out.printf("Highest Score  : %.2f (%s)\n", highest, highestStudent);
        System.out.printf("Lowest Score   : %.2f (%s)\n", lowest, lowestStudent);
        System.out.println("==================================");
    }
}