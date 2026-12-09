
import java.util.Scanner;

// Enumeration
enum Result {
    PASS, FAIL, ABSENT
}

// Student class
class Student {
    String USN;
    String Name;
    Integer Marks;  // Wrapper class
    Result ResultStatus;

    // Method to accept student details
    void acceptDetails() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter USN: ");
        USN = sc.nextLine();

        System.out.print("Enter Name: ");
        Name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        // Autoboxing
        Marks = marks;
    }

    // Method to calculate result
    void calculateResult() {

        // Unboxing
        int m = Marks;

        if (m == -1) {
            ResultStatus = Result.ABSENT;
        }
        else if (m >= 40) {
            ResultStatus = Result.PASS;
        }
        else {
            ResultStatus = Result.FAIL;
        }
    }

    // Method to display result
    void displayResult() {
        System.out.println("\n----- STUDENT RESULT -----");
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Marks: " + Marks);
        System.out.println("Result Status: " + ResultStatus);
    }
}

// Main class
public class OnlineExamination {
    public static void main(String[] args) {

        Student s = new Student();

        s.acceptDetails();
        s.calculateResult();
        s.displayResult();

        System.out.println("Karthik M M");
        System.out.println("1WN25CS105");
    }
}
