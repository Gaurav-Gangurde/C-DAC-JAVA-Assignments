class PersonOverload {
    private String name;
    private int age;
    private String country;

    // Default constructor
    public PersonOverload() {
        this.name = "Unknown";
        this.age = 0;
        this.country = "Unknown";
    }

    // Parameterized constructor
    public PersonOverload(String name, int age, String country) {
        this.name = name;
        this.age = age;
        this.country = country;
    }

    public void displayDetails() {
        System.out.println("Name: " + name + ", Age: " + age + ", Country: " + country);
    }
}

public class Q3_PersonOverload {
    public static void main(String[] args) {
        PersonOverload p1 = new PersonOverload(); // Using default constructor
        PersonOverload p2 = new PersonOverload("Charlie", 30, "UK"); // Using parameterized constructor

        System.out.println("Person 1 details:");
        p1.displayDetails();
        
        System.out.println("Person 2 details:");
        p2.displayDetails();
    }
}
