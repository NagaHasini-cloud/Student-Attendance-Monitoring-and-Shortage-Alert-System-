import java.util.ArrayList;
import java.util.Scanner;
 
class Student {
    int rollNo;
    String name;
    String department;
    int totalClasses;
    int presentClasses;
 
    Student(int rollNo, String name, String department) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.totalClasses = 0;
        this.presentClasses = 0;
    }
 
    double calculateAttendance() {
        if (totalClasses == 0) {
            return 0.0;
        }
 
        return (presentClasses * 100.0) / totalClasses;
    }
}
 
public class StudentAttendanceSystem {
 
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
 
    static final double REQUIRED_ATTENDANCE = 75.0;
 
    // Find student using roll number
    static Student findStudent(int rollNo) {
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                return s;
            }
        }
        return null;
    }
 
    // Add student
    static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();
 
        if (findStudent(rollNo) != null) {
            System.out.println("Student already exists!");
            return;
        }
 
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
 
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
 
        students.add(new Student(rollNo, name, department));
 
        System.out.println("Student added successfully!");
    }
 
    // Display students
    static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
 
        System.out.println("\n--- STUDENT DETAILS ---");
 
        for (Student s : students) {
            System.out.println("Roll Number: " + s.rollNo);
            System.out.println("Name: " + s.name);
            System.out.println("Department: " + s.department);
            System.out.println("-----------------------");
        }
    }
 
    // Mark attendance
    static void markAttendance() {
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
 
        Student s = findStudent(rollNo);
 
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
 
        System.out.println("1. Present");
        System.out.println("2. Absent");
        System.out.print("Enter attendance status: ");
 
        int choice = sc.nextInt();
 
        if (choice == 1) {
            s.presentClasses++;
            s.totalClasses++;
            System.out.println("Attendance marked as Present.");
        } else if (choice == 2) {
            s.totalClasses++;
            System.out.println("Attendance marked as Absent.");
        } else {
            System.out.println("Invalid choice!");
        }
    }
 
    // Display individual attendance
    static void viewAttendance() {
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
 
        Student s = findStudent(rollNo);
 
        if (s == null) {
            System.out.println("Student not found!");
            return;
        }
 
        double percentage = s.calculateAttendance();
 
        System.out.println("\n--- ATTENDANCE DETAILS ---");
        System.out.println("Name: " + s.name);
        System.out.println("Total Classes: " + s.totalClasses);
        System.out.println("Present Classes: " + s.presentClasses);
        System.out.printf("Attendance: %.2f%%\n", percentage);
 
        if (percentage < REQUIRED_ATTENDANCE) {
            System.out.println("WARNING: Attendance Shortage!");
        } else {
            System.out.println("Attendance Status: Sufficient");
        }
    }
 
    // Display shortage alerts
    static void shortageAlerts() {
        boolean found = false;
 
        System.out.println("\n--- SHORTAGE ALERTS ---");
 
        for (Student s : students) {
            if (s.totalClasses > 0 &&
                s.calculateAttendance() < REQUIRED_ATTENDANCE) {
 
                System.out.println("Name: " + s.name);
                System.out.println("Roll Number: " + s.rollNo);
 
                System.out.printf(
                    "Attendance: %.2f%%\n",
                    s.calculateAttendance()
                );
 
                System.out.println("Alert: Attendance below 75%!");
                System.out.println("-----------------------");
 
                found = true;
            }
        }
 
        if (!found) {
            System.out.println("No attendance shortages found.");
        }
    }
 
    // Main menu
    public static void main(String[] args) {
 
        int choice;
 
        do {
            System.out.println("\n================================");
            System.out.println(" STUDENT ATTENDANCE SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Attendance");
            System.out.println("5. Shortage Alerts");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
 
            choice = sc.nextInt();
 
            switch (choice) {
                case 1:
                    addStudent();
                    break;
 
                case 2:
                    viewStudents();
                    break;
 
                case 3:
                    markAttendance();
                    break;
 
                case 4:
                    viewAttendance();
                    break;
 
                case 5:
                    shortageAlerts();
                    break;
 
                case 6:
                    System.out.println("Thank you for using the system!");
                    break;
 
                default:
                    System.out.println("Invalid choice! Try again.");
            }
 
        } while (choice != 6);
 
        sc.close();
    }
}

 