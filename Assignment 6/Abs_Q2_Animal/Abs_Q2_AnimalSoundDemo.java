// Abstraction - Problem 2: Create an abstract class Animal with an abstract method void sound().
// Then, create three subclasses, Dog, Cat, and Cow, each implementing the sound method with their
// respective sounds. Write a main method to create instances of Dog, Cat, and Cow, and invoke the
// sound method on each instance.
public class Abs_Q2_AnimalSoundDemo {
    public static void main(String[] args) {
        new Abs_Q2_Dog().sound();
        new Abs_Q2_Cat().sound();
        new Abs_Q2_Cow().sound();
    }
}
