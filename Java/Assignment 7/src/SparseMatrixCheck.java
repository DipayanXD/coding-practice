public class SparseMatrixCheck {
    public static void main(String[] args) {
        int[][] matrix = {
            {0, 0, 3, 0},
            {0, 0, 0, 0},
            {5, 0, 0, 9}
        };

        int zeroCount = 0;
        int nonZeroCount = 0;

        System.out.println("Given Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
                if (matrix[i][j] == 0) {
                    zeroCount++;
                } else {
                    nonZeroCount++;
                }
            }
            System.out.println();
        }

        System.out.println("Zero elements: " + zeroCount);
        System.out.println("Non-zero elements: " + nonZeroCount);

        if (zeroCount > nonZeroCount) {
            System.out.println("Result: The matrix is a Sparse Matrix.");
        } else {
            System.out.println("Result: The matrix is NOT a Sparse Matrix.");
        }
    }
}
