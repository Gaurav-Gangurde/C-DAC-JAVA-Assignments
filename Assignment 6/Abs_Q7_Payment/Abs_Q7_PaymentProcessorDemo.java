// Abstraction - Problem 7: Interface with Multiple Implementations - Create an interface Payment with
// a method pay(). Implement this interface in two classes CreditCardPayment and PaypalPayment.
// Write a PaymentProcessor class that uses the Payment interface to process payments.
public class Abs_Q7_PaymentProcessorDemo {
    public static void main(String[] args) {
        Abs_Q7_PaymentProcessor processor = new Abs_Q7_PaymentProcessor();
        processor.processPayment(new Abs_Q7_CreditCardPayment(), 150.0);
        processor.processPayment(new Abs_Q7_PaypalPayment(), 75.50);
    }
}
