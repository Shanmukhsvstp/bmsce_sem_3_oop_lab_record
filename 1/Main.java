
import java.util.Scanner;

class Student {
    String USN, Name;

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter USN and Name: ");
        USN = sc.nextLine();
        Name = sc.nextLine();
    }

    void display() {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.accept();
        s2.accept();

        s1.display();
        s2.display();
    }
}
