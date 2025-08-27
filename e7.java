public class MultiDimArray {
    public static void main(String[] args) {
        // Step 1: Create a 3x3 array
        int[][] arr = new int[3][3];

        // Step 2: Fill it with multiplication table values
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = (i + 1) * (j + 1);
            }
        }

        // Step 3: Print the 2D array in matrix form
        System.out.println("3x3 Multiplication Table:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + "\t"); // tab space for alignment
            }
            System.out.println(); // move to next row
        }
    }
}
