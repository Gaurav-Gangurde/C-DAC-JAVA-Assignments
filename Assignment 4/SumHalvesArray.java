import java.util.Scanner;

public class SumHalvesArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int sumFirstHalf = 0;
        int sumSecondHalf = 0;
        
        int mid = n / 2;
        
        for (int i = 0; i < mid; i++) {
            sumFirstHalf += arr[i];
        }
        
        for (int i = mid; i < n; i++) {
            sumSecondHalf += arr[i];
        }
        
        System.out.println("Sum of first half: " + sumFirstHalf);
        System.out.println("Sum of second half: " + sumSecondHalf);
        sc.close();
    }
}
