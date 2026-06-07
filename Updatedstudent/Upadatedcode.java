package Updatedstudent;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 1. Encapsulated class (Private variables + Getters/Setters)
class StudentDetails {
    private int age;
    private int rollNo;
    private String name;
    private long phoneNumber;

    // Getters and Setters
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getRollNo() { return rollNo; }
    public void setRollNo(int rollNo) { this.rollNo = rollNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public long getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(long phoneNumber) { this.phoneNumber = phoneNumber; }
}

public class Upadatedcode {
    static Scanner sc = new Scanner(System.in);
    static List<StudentDetails> studentList = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("<<--- Student Management System --->>");
        while (true) {
            showMenu();
        }
    }

    static void showMenu() {
        System.out.println("\n1. Add Student\n2. Delete Student\n3. Show All\n4. Search\n5. Update\n6. Exit");
        int choice = sc.nextInt();
        switch (choice) {
            case 1 -> addStudent();
            case 2 -> deleteStudent();
            case 3 -> showAll();
            case 4 -> searchStudent();
            case 5 -> updateStudent();
            case 6 -> System.exit(0);
            default -> System.out.println("Invalid choice!");
        }
    }

    static void addStudent() {
        System.out.println("Enter Roll No: ");
        int roll = sc.nextInt();
        
        for (StudentDetails s : studentList) {
            if (s.getRollNo() == roll) {
                System.out.println("Error: Roll number already exists!");
                return;
            }
        }

        StudentDetails newStudent = new StudentDetails();
        newStudent.setRollNo(roll);
        
        System.out.println("Enter Age: ");
        newStudent.setAge(sc.nextInt());
        sc.nextLine(); 
        
        System.out.println("Enter Name: ");
        newStudent.setName(sc.nextLine());
        
        System.out.println("Enter Phone: ");
        newStudent.setPhoneNumber(sc.nextLong());
        
        studentList.add(newStudent);
        System.out.println("Added Successfully!");
    }

    static void deleteStudent() {
        System.out.println("Enter Roll No to delete: ");
        int roll = sc.nextInt();
        boolean removed = studentList.removeIf(s -> s.getRollNo() == roll);
        if (removed) System.out.println("Deleted successfully.");
        else System.out.println("Student not found.");
    }

    static void showAll() {
        if (studentList.isEmpty()) System.out.println("No data found.");
        else studentList.forEach(s -> System.out.println("Roll: " + s.getRollNo() + ", Name: " + s.getName()));
    }

    static void searchStudent() {
        System.out.println("Enter Roll No: ");
        int roll = sc.nextInt();
        for (StudentDetails s : studentList) {
            if (s.getRollNo() == roll) {
                System.out.println("Found: " + s.getName() + " | Age: " + s.getAge());
                return;
            }
        }
        System.out.println("Not found.");
    }

    static void updateStudent() {
        System.out.println("Enter Roll No to update: ");
        int roll = sc.nextInt();
        for (StudentDetails s : studentList) {
            if (s.getRollNo() == roll) {
                System.out.println("1. Update Name\n2. Update Age\nChoice: ");
                int ch = sc.nextInt(); 
                sc.nextLine();
                if (ch == 1) { System.out.println("New Name: "); s.setName(sc.nextLine()); }
                else { System.out.println("New Age: "); s.setAge(sc.nextInt()); }
                return;
            }
        }
        System.out.println("Not found.");
    }
}