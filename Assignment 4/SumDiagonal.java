import java.util.Scanner;

public class SumDiagonal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the square matrix (N x N): ");
        int n = sc.nextInt();
        
        int[][] mat = new int[n][n];
        int mainDiagonalSum = 0;
        int antiDiagonalSum = 0;
        
        System.out.println("Enter elements of the matrix:");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                mat[i][j] = sc.nextInt();
                if (i == j) {
                    mainDiagonalSum += mat[i][j];
                }
                if (i + j == n - 1) {
                    antiDiagonalSum += mat[i][j];
                }
            }
        }
        
        System.out.println("Sum of main diagonal elements: " + mainDiagonalSum);
        System.out.println("Sum of anti-diagonal elements: " + antiDiagonalSum);
        sc.close();
    }
}
