 package studentmanagement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Studentdetails {
    int age;
    int roll_no;
    String name;
    long phonenumber;
}
public class student {
    static int n;
    static int d;
    static Scanner sc = new Scanner(System.in);
    static List<Studentdetails> stud = new ArrayList<>();
    // obj of class
    void menu() {
        System.out.println("1) for add student details:");
        System.out.println("2)Dellete student details: ");
        System.out.println("3)Enter to show data: ");
        System.out.println("4)Search student: ");
        System.out.println("5)Upadate any value: ");
        System.out.println("6) for exit... ");
        d = sc.nextInt();
        switch (d) {
            case 1:
                addvalues();
                break;
            case 2:
                delvalues();
                break;
            case 3:
                showvalue();
                break;
            case 4:
                searchstudent();
                break;
            case 5:
                 updateStudent();
                break;
            case 6:
                System.out.println("exiting..bye...");
                System.exit(0);
                break;
            default:
                System.out.println("Worng input: ");    
        }
    }// menu ends
    /// for addvalues:-
    void addvalues() {
        Studentdetails obj = new Studentdetails();
        System.out.println("Check krlun pehley roll number: ");
        int inputRoll=sc.nextInt();
    for (int i = 0; i < stud.size(); i++) {
        if (stud.get(i).roll_no == inputRoll) {
            System.out.println("Error: Yeh Roll Number pehle se exist karta hai!.");
            return; // Ye method ko yahin rok dega, aage ka code execute nahi hoga
        }
    }
        System.out.println("Input the student details for example age: ");
        obj.age = sc.nextInt();
        System.out.println("Roll_no: ");
        obj.roll_no = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter name: ");
        obj.name = sc.nextLine();
        System.out.println("Enter Phone number: ");
        obj.phonenumber = sc.nextLong();
       
        stud.add(obj);

        System.out.println("Student Added Successfully! ");
    }
    void delvalues() {
        if(!stud.isEmpty()){
        System.out.println("Roll number btao: ");
        int n = sc.nextInt();
        for (int i = 0; i < stud.size(); i++) {
            Studentdetails search = stud.get(i);
            if (search.roll_no == n) {
                stud.remove(i);
                System.out.println(
                        "Student of roll_no:" + search.roll_no + " has been delletd: " + " Name: " + search.name);
                        break;
            }
        }
    }else{
        System.out.println("There r no memebers to dellete ");
    }
    }
    void showvalue() {

        System.out.println("\n--- Student all data: ---");
        if (!stud.isEmpty()) {
        for (int i = 0; i < stud.size(); i++) {
            Studentdetails s = stud.get(i);
            System.out.println(
                    "Roll No: " + s.roll_no + ", Name: " + s.name + ", Age: " + s.age + ", Phone: " + s.phonenumber);
        }
        }else{
            System.out.println("There is no student data available: ");
        }
       
    }
   
   void updateStudent() {
    System.out.println("What do you want to update?");
    System.out.println("1. Name");
    System.out.println("2. Age");
    System.out.println("3. Phone");

    int choice = sc.nextInt();    

    switch(choice) {
        case 1:
              updatename();
        break;
        case 2:
            updateage();
            break;
        case 3:
             updatephone();
            break;
        default: 
               System.out.println("Invalid option: ");
    }
} 
    void searchstudent() {
        System.out.println("Enter roll no of student :");
        int n = sc.nextInt();
        int count = 1;
        for (int i = 0; i < stud.size(); i++) {
            Studentdetails search = stud.get(i);
            if (search.roll_no == n) {
                count++;
                System.out.println("Name: " + search.name+" Roll_no: "+search.roll_no+" Age: "+search.age+" Phone number: "+search.phonenumber);
                break;
            }

        }
        if (count == 1) {
            System.out.println("Student " + n + " not found");
        }

    }
    void updateage(){
          System.out.println("Enter roll no: ");
        int roll = sc.nextInt();
        
        // FIX: Clear the leftover newline character from the buffer
        sc.nextLine(); 

        for (int i = 0; i < stud.size(); i++) {
            Studentdetails list = stud.get(i);
            if (list.roll_no == roll) {
                System.out.println("Enter new age: ");  
                list.age = sc.nextInt();
                System.out.println("Age updated.");
                break;
            }
        }
    }
    
    void updatename() {
        System.out.println("Enter roll no: ");
        int roll = sc.nextInt();
        
        sc.nextLine(); 

        for (int i = 0; i < stud.size(); i++) {
            Studentdetails list = stud.get(i);
            if (list.roll_no == roll) {
                System.out.println("Enter new name: ");  
                list.name = sc.nextLine();
                System.out.println("Name updated.");
                break;
            }
        }
    }
    void updatephone()
    {
         System.out.println("Enter roll no: ");
        int roll = sc.nextInt();
        
        sc.nextLine(); 

        for (int i = 0; i < stud.size(); i++) {
            Studentdetails list = stud.get(i);
            if (list.roll_no == roll) {
                System.out.println("Enter new Phone number: ");  
                list.phonenumber = sc.nextLong();
                System.out.println("Phone number updated.");
                break;
            }
        }
    }
    public static void main(String args[]) {
        student access = new student();
        System.out.println("<<---Its student management system: ---->>");
        while (true) {
            access.menu();

        }

    }
}
