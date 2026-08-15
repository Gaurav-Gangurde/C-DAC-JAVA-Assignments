// Abstraction - Problem 8: Anonymous Inner Class Implementing an Interface - Create an interface
// Greeting with a method sayHello(). Write a method generateGreeting() in another class that uses
// an anonymous inner class to implement the Greeting interface and prints a greeting message.
public class Abs_Q8_AnonymousInnerInterfaceDemo {
    public void generateGreeting() {
        Abs_Q8_Greeting g = new Abs_Q8_Greeting() {
            public void sayHello() { System.out.println("Hello from Anonymous Inner Class!"); }
        };
        g.sayHello();
    }
    public static void main(String[] args) {
        new Abs_Q8_AnonymousInnerInterfaceDemo().generateGreeting();
    }
}
