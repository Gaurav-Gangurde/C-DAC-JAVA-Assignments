// Abstraction - Problem 3: Create an abstract class Appliance with fields for brand and power
// consumption, and an abstract method void turnOn(). Create three subclasses, WashingMachine,
// Refrigerator, and Microwave, each providing their own implementation of the turnOn method. Write
// a main method to create instances of WashingMachine, Refrigerator, and Microwave, and invoke
// the turnOn method on each instance to display brand and power consumed.
public class Abs_Q3_ApplianceDemo {
    public static void main(String[] args) {
        new Abs_Q3_WashingMachine("LG", 1500).turnOn();
        new Abs_Q3_Refrigerator("Samsung", 500).turnOn();
        new Abs_Q3_Microwave("Panasonic", 1200).turnOn();
    }
}
