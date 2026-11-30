
import java.util.Scanner;

class Student {

    String usn;
    String name;

    Scanner sc = new Scanner(System.in);

    void accept() {
        System.out.print("Enter USN: ");
        usn = sc.nextLine();

        System.out.print("Enter Name: ");
        name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + usn);
        System.out.println("Name: " + name);
    }
}

public class StudentDemo {

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println("Enter First Student Details");
        s1.accept();

        System.out.println("\nEnter Second Student Details");
        s2.accept();

        System.out.println("\nStudent Details");

        s1.display();

        System.out.println();

        s2.display();
    }
}
