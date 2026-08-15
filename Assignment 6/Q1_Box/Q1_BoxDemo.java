// Question 1: Create class Box and Box3d. Box3d is extended class of Box.
// Include constructor, set value of length, breadth, height. Find out area and volume.
public class Q1_BoxDemo {
    public static void main(String[] args) {
        Q1_Box3d myBox = new Q1_Box3d(10, 20, 30);
        System.out.println("Area: " + myBox.getArea());
        System.out.println("Volume: " + myBox.getVolume());
    }
}
