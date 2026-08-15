import java.util.Scanner;
import java.util.Arrays;

public class NthLargestSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        System.out.print("Enter N to find Nth smallest and largest: ");
        int k = sc.nextInt();
        
        if (k > 0 && k <= n) {
            Arrays.sort(arr);
            System.out.println(k + "th smallest element: " + arr[k - 1]);
            System.out.println(k + "th largest element: " + arr[n - k]);
        } else {
            System.out.println("Invalid value of N.");
        }
        sc.close();
    }
}
