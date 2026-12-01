
import java.util.Scanner;
import java.util.ArrayList;

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("      STUDENT GRADE TRACKER");
            System.out.println("================================");

            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Average");
            System.out.println("4. Find Highest Score");
            System.out.println("5. Find Lowest Score");
            System.out.println("6. Display Summary Report");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter student marks: ");
                    int marks = sc.nextInt();
                    sc.nextLine();

                    if (marks >= 0 && marks <= 100) {
                        students.add(new Student(name, marks));
                        System.out.println("Student added successfully!");
                    } else {
                        System.out.println("Invalid marks! Enter marks between 0 and 100.");
                    }
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        System.out.println("\n===== STUDENT DETAILS =====");

                        for (Student s : students) {
                            System.out.println("Name: " + s.name);
                            System.out.println("Marks: " + s.marks);
                            System.out.println("--------------------------");
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No student records available!");
                    } else {
                        int total = 0;

                        for (Student s : students) {
                            total += s.marks;
                        }

                        double average = (double) total / students.size();

                        System.out.println("Average Marks: " + average);
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No student records available!");
                    } else {
                        int highest = students.get(0).marks;

                        for (Student s : students) {
                            if (s.marks > highest) {
                                highest = s.marks;
                            }
                        }

                        System.out.println("Highest Score: " + highest);
                    }
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No student records available!");
                    } else {
                        int lowest = students.get(0).marks;

                        for (Student s : students) {
                            if (s.marks < lowest) {
                                lowest = s.marks;
                            }
                        }

                        System.out.println("Lowest Score: " + lowest);
                    }
                    break;

                case 6:
                    if (students.isEmpty()) {
                        System.out.println("No student records available!");
                    } else {
                        int total = 0;
                        int highest = students.get(0).marks;
                        int lowest = students.get(0).marks;

                        for (Student s : students) {
                            total += s.marks;

                            if (s.marks > highest) {
                                highest = s.marks;
                            }

                            if (s.marks < lowest) {
                                lowest = s.marks;
                            }
                        }

                        double average = (double) total / students.size();

                        System.out.println("\n===== SUMMARY REPORT =====");
                        System.out.println("Total Students: " + students.size());
                        System.out.println("Average Marks: " + average);
                        System.out.println("Highest Score: " + highest);
                        System.out.println("Lowest Score: " + lowest);
                    }
                    break;

                case 7:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
