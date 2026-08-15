// Abstraction - Problem 10: Anonymous Inner Class Extending a Regular Class - Create a class
// Printer with a method printMessage(). Write a method createPrinter() in another class that
// uses an anonymous inner class to extend Printer and overrides the printMessage() method.
public class Abs_Q10_AnonymousInnerRegularClassDemo {
    public void createPrinter() {
        Abs_Q10_Printer p = new Abs_Q10_Printer() {
            @Override
            public void printMessage() { System.out.println("Overridden Printer Message from Anonymous Inner Class"); }
        };
        p.printMessage();
    }
    public static void main(String[] args) {
        new Abs_Q10_AnonymousInnerRegularClassDemo().createPrinter();
    }
}
