import java.util.Arrays;

public class CopyArrayExample {
    public static void main(String[] args) {
        // Original array
        int[] arr1 = {1, 2, 3};

        // Just assigning reference (NOT a real copy)
        int[] arr2 = arr1;

        // Modify arr2
        arr2[0] = 99;

        // Print both arrays
        System.out.println("After reference assignment:");
        System.out.println("arr1 = " + Arrays.toString(arr1));
        System.out.println("arr2 = " + Arrays.toString(arr2));

        // Real copy using Arrays.copyOf()
        int[] arr3 = Arrays.copyOf(arr1, arr1.length);

        // Modify arr3
        arr3[1] = 77;

        // Print all arrays
        System.out.println("\nAfter real copy with Arrays.copyOf:");
        System.out.println("arr1 = " + Arrays.toString(arr1));
        System.out.println("arr3 = " + Arrays.toString(arr3));
    }
}
