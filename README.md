# CodeAlpha_studentGradeTracker
Java program to manage student grades using OOP concepts .Internship Task 1-CodeAlpha
import java.util.*;

class Student {
    private String id;
    private String name;
    private List<Integer> marks;

    public Student(String id, String name) {
        this.id = id;
        this.name = name;
        this.marks = new ArrayList<>();
    }

    public void addMark(int mark) {
        marks.add(mark);
    }

    public double getAverage() {
        if (marks.isEmpty()) return 0.0;
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.size();
    }

    public int getHighest() {
        if (marks.isEmpty()) return 0;
        return Collections.max(marks);
    }

    public int getLowest() {
        if (marks.isEmpty()) return 0;
        return Collections.min(marks);
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name +
               ", Marks: " + marks +
               ", Average: " + String.format("%.2f", getAverage()) +
               ", Highest: " + getHighest() +
               ", Lowest: " + getLowest();
    }
}

class GradeBook {
    private List<Student> students;

    public GradeBook() {
        students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.toString().contains(id)) return s;
        }
        return null;
    }

    public void displaySummary() {
        if (students.isEmpty()) {
            System.out.println("No student data available.");
            return;
        }
        System.out.println("\n===== STUDENT SUMMARY =====");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GradeBook gradeBook = new GradeBook();
        int choice;

        do {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. Enter Marks for Student");
            System.out.println("3. Show All Students Summary");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Student ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();
                    gradeBook.addStudent(new Student(id, name));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    String sid = sc.nextLine();
                    Student found = gradeBook.findStudent(sid);
                    if (found == null) {
                        System.out.println("Student not found!");
                    } else {
                        System.out.print("Enter number of marks: ");
                        int n = sc.nextInt();
                        for (int i = 0; i < n; i++) {
                            System.out.print("Enter mark " + (i + 1) + ": ");
                            int mark = sc.nextInt();
                            found.addMark(mark);
                        }
                        System.out.println("Marks added successfully!");
                    }
                    break;

                case 3:
                    gradeBook.displaySummary();
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
