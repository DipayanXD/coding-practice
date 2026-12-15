public class SparseMatrix {
    public static void main(String[] args) {
        int[][] a = {
            {0, 0, 3},
            {0, 0, 0},
            {4, 0, 0}
        };
        int zero = 0, nonZero = 0;

        for (int[] row : a)
            for (int x : row)
                if (x == 0) zero++;
                else nonZero++;

        if (zero > nonZero) System.out.println("Sparse Matrix");
        else System.out.println("Not a Sparse Matrix");
    }
}
