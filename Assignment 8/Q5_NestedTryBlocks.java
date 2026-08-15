public class Q5_NestedTryBlocks {
    public static void main(String[] args) {
        try {
            // First nested try
            try {
                int a = 10;
                int b = 0;
                int result = a / b;
                System.out.println("Result of division: " + result);
            } catch (ArithmeticException e) {
                System.out.println("Error in first nested try: ArithmeticException - Division by zero.");
            }

            // Second nested try
            try {
                int[] arr = new int[5];
                arr[10] = 50; // Accessing out of bounds index
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error in second nested try: ArrayIndexOutOfBoundsException.");
            }
        } finally {
            System.out.println("Nested try block operations are complete.");
        }
    }
}
