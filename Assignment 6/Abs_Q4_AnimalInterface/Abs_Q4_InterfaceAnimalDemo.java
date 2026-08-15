// Abstraction - Problem 4: Task: Create an interface Animal with methods makeSound() and eat().
// Implement this interface in two classes Dog and Cat.
public class Abs_Q4_InterfaceAnimalDemo {
    public static void main(String[] args) {
        Abs_Q4_Dog dog = new Abs_Q4_Dog();
        dog.makeSound(); dog.eat();
        Abs_Q4_Cat cat = new Abs_Q4_Cat();
        cat.makeSound(); cat.eat();
    }
}
