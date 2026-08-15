// Question 3: Write a program to give example for multilevel inheritance in Java.
public class Q3_MultilevelInheritanceDemo {
    public static void main(String[] args) {
        Q3_Child c = new Q3_Child();
        c.displayGrandparent();
        c.displayParent();
        c.displayChild();
    }
}
