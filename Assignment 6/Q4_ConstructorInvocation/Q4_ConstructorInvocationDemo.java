// Question 4: Demonstrate calling the constructor of the base class from the constructor
// of the derived class. Create objects of person and employee classes to show the order
// of invocation of constructors.
public class Q4_ConstructorInvocationDemo {
    public static void main(String[] args) {
        System.out.println("Creating Person object:");
        Q4_Person p = new Q4_Person();
        
        System.out.println("\nCreating Employee object:");
        Q4_Employee e = new Q4_Employee();
    }
}
