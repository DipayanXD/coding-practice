import java.util.Scanner;

public class IdentityMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size N for the N x N Identity Matrix: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Matrix size N must be positive.");
            sc.close();
            return;
        }

        int[][] identity = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                identity[i][j] = (i == j) ? 1 : 0;
            }
        }

        System.out.println(n + " x " + n + " Identity Matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(identity[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
