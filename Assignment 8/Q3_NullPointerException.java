public class Q3_NullPointerException {
    public static void main(String[] args) {
        String str = null;

        try {
            System.out.println("Length of string: " + str.length());
        } catch (NullPointerException e) {
            System.out.println("Error: Attempted to call a method on a null object.");
        } finally {
            System.out.println("String operation is complete.");
        }
    }
}
