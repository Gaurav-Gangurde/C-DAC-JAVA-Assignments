// Part 1: Composition and Aggregation (Address & Person)
class Address {
    private String street;
    private String city;
    private String state;

    public Address(String street, String city, String state) {
        this.street = street;
        this.city = city;
        this.state = state;
    }

    @Override
    public String toString() {
        return street + ", " + city + ", " + state;
    }
}

class PersonWithAddress {
    private String name;
    private Address address; // Demonstrates composition / aggregation

    public PersonWithAddress(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public void displayDetails() {
        System.out.println("Person Name: " + name);
        System.out.println("Address: " + address.toString());
    }
}

// Part 2: Student class with Encapsulation (name, age, GPA)
class StudentEncapsulated {
    private String name;
    private int age;
    private double gpa;

    // Getters and Setters
    public String getName() { 
        return name; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }

    public int getAge() { 
        return age; 
    }
    
    public void setAge(int age) { 
        if (age > 0) {
            this.age = age; 
        }
    }

    public double getGpa() { 
        return gpa; 
    }
    
    public void setGpa(double gpa) { 
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa; 
        }
    }
    
    public void displayStudentInfo() {
        System.out.println("Student: " + name + ", Age: " + age + ", GPA: " + gpa);
    }
}

public class Q9_CompositionApp {
    public static void main(String[] args) {
        System.out.println("--- Composition and Aggregation Example ---");
        Address addr = new Address("123 Main St", "Springfield", "IL");
        PersonWithAddress p = new PersonWithAddress("Homer Simpson", addr);
        p.displayDetails();
        
        System.out.println("\n--- Encapsulation Example ---");
        StudentEncapsulated student = new StudentEncapsulated();
        student.setName("Bart Simpson");
        student.setAge(10);
        student.setGpa(2.5); // Modified through setter
        student.displayStudentInfo();
    }
}
