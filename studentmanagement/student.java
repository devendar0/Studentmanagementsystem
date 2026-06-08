 package studentmanagement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Studentdetails {
    private int age;
    private int roll_no;
    private String name;
    private long phonenumber;
    public int getAge(){
     return age;
    }
   public void set(int age){
         this.age=age;
    }
    public void setRoll_no(int roll_no) {
        this.roll_no = roll_no;
    }
    public int getRoll_no() {
        return roll_no;
    }

    public void setname(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setPhonenumber(long phonenumber) {
        this.phonenumber = phonenumber;
    }
    public long getPhonenumber() {
        return phonenumber;
    }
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
        Studentdetails c=stud.get(i);
        if (c.getRoll_no()== inputRoll) {
            System.out.println("Error: Yeh Roll Number pehle se exist karta hai!.");
            return; // Ye method ko yahin rok dega, aage ka code execute nahi hoga
        }
    }
        System.out.println("Input the student details for example age: ");
        obj.set(sc.nextInt());
        obj.setRoll_no(inputRoll);
        sc.nextLine(); 
        System.out.println("Enter name: ");
        obj.setname(sc.nextLine());
        System.out.println("Enter Phone number: ");
        obj.setPhonenumber(sc.nextLong());
       
        stud.add(obj);

        System.out.println("Student Added Successfully! ");
    }
    void delvalues() {
        if(!stud.isEmpty()){
        System.out.println("Roll number btao: ");
        int n = sc.nextInt();
        for (int i = 0; i < stud.size(); i++) {
            Studentdetails search = stud.get(i);
            if (search.getRoll_no() == n) {
                stud.remove(i);
                System.out.println(
                        "Student of roll_no:" + search.getRoll_no() + " has been delletd: " + "| Name: " + search.getName());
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
            System.out.println("Roll No: " + s.getRoll_no() + "|, Name: " + s.getName() + "|, Age: " + s.getAge() + "|, Phone: " + s.getPhonenumber());
        }
        }else{
            System.out.println("There is no student data available for this roll_no: ");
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
        boolean bool = true;
        for (int i = 0; i < stud.size(); i++) {
            Studentdetails search = stud.get(i);
            if (search.getRoll_no() == n) {
                bool=false;
                System.out.println("Name: " + search.getName()+" Roll_no: "+search.getRoll_no()+" Age: "+search.getAge()+" Phone number: "+search.getPhonenumber());
                break;
            }

        }
        if (bool) {
            System.out.println("Student " + n + " not found");
        }

    }
    void updateage(){
          System.out.println("Enter roll no: ");
          int roll = sc.nextInt();
        
        boolean bool = true;
        for (int i = 0; i < stud.size(); i++) {
            Studentdetails list = stud.get(i);
            if (list.getRoll_no() == roll) {
                bool=false;
                System.out.println("Enter new age: ");  
                list.set(sc.nextInt());
                System.out.println("Age updated.");
                break;
            }
        }
    if (bool) {
            System.out.println("To update age this roll_no student does not exist:");
        }
    }
    
    void updatename() {
        System.out.println("Enter roll no: ");
        int roll = sc.nextInt();
        
        sc.nextLine(); 
        boolean bool=false;
        for (int i = 0; i < stud.size(); i++) {
            Studentdetails list = stud.get(i);
            if (list.getRoll_no() == roll) {
                bool=true;
                System.out.println("Enter new name: ");  
                list.setname(sc.nextLine());
                System.out.println("Name updated.");
                break;
            }
        }
        if (bool==false) {
            System.out.println("For this roll-no student does not exist:");
        }
    }
    void updatephone()
    {
         System.out.println("Enter roll no: ");
        int roll = sc.nextInt();
        
        boolean b=true;
        for (int i = 0; i < stud.size(); i++) {
            Studentdetails list = stud.get(i);
            if (list.getRoll_no() == roll) {
                b=false;
                System.out.println("Enter new Phone number: ");  
                list.setPhonenumber(sc.nextLong());
                System.out.println("Phone number updated.");
                break;
            }
        }
        if (b==true) {
            System.out.println("Phone number for this roll_no doesnt exist:");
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
