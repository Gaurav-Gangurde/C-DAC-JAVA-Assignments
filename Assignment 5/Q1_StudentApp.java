import java.util.Scanner;

class Student {
    private int rollno;
    private String name;
    private int age;

    public void SetData(int rollno, String name, int age) {
        this.rollno = rollno;
        this.name = name;
        this.age = age;
    }

    public void GetData() {
        System.out.println("Roll No: " + rollno + ", Name: " + name + ", Age: " + age);
    }
}

public class Q1_StudentApp {
    public static void main(String[] args) {
        Student s1 = new Student();
        // Initializes the first at run-time (hardcoded in code)
        s1.SetData(101, "Alice", 20); 

        Scanner scanner = new Scanner(System.in);
        Student s2 = new Student();
        
        // Reading from console for the second object
        System.out.print("Enter roll no for student 2: ");
        int rollno = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        System.out.print("Enter name for student 2: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter age for student 2: ");
        int age = scanner.nextInt();
        
        s2.SetData(rollno, name, age);

        System.out.println("\n--- Student Details ---");
        System.out.print("Student 1 - ");
        s1.GetData();
        System.out.print("Student 2 - ");
        s2.GetData();
        
        scanner.close();
    }
}
