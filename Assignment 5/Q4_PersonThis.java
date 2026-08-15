class PersonThis {
    private String name;
    private int age;

    public PersonThis(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayDetails() {
        // Using 'this' keyword to differentiate between class variables and parameters (if any)
        System.out.println("Name: " + this.name + ", Age: " + this.age);
    }

    public void compareAge(PersonThis other) {
        if (this.age > other.age) {
            System.out.println(this.name + " is older than " + other.name);
        } else if (this.age < other.age) {
            System.out.println(this.name + " is younger than " + other.name);
        } else {
            System.out.println(this.name + " and " + other.name + " are of the same age.");
        }
    }
}

public class Q4_PersonThis {
    public static void main(String[] args) {
        PersonThis p1 = new PersonThis("David", 22);
        PersonThis p2 = new PersonThis("Eve", 24);
        PersonThis p3 = new PersonThis("Frank", 22);

        System.out.println("Details:");
        p1.displayDetails();
        p2.displayDetails();
        
        System.out.println("\nComparisons:");
        p1.compareAge(p2);
        p2.compareAge(p1);
        p1.compareAge(p3);
    }
}
