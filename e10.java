public class MatrixDiagonalSum {
    public static void main(String[] args) {
        // Step 1: Create and fill 3x3 matrix with numbers 1–9
        int[][] matrix = new int[3][3];
        int num = 1;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = num++;
            }
        }

        // Step 2: Print matrix
        System.out.println("3x3 Matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(matrix[i][j] + "\t");
            }
            System.out.println();
        }

        // Step 3: Find primary diagonal sum
        int primarySum = 0;
        for (int i = 0; i < 3; i++) {
            primarySum += matrix[i][i]; // elements [0][0], [1][1], [2][2]
        }

        // Step 4: Find secondary diagonal sum
        int secondarySum = 0;
        for (int i = 0; i < 3; i++) {
            secondarySum += matrix[i][2 - i]; // elements [0][2], [1][1], [2][0]
        }

        // Step 5: Print results
        System.out.println("\nPrimary Diagonal Sum = " + primarySum);
        System.out.println("Secondary Diagonal Sum = " + secondarySum);
    }
}
