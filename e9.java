import java.util.Arrays;

public class ReverseArray {
    
    // Method to reverse array in-place
    static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            // swap arr[left] and arr[right]
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        // Step 1: Create array
        int[] arr = {1, 2, 3, 4, 5};

        // Print original array
        System.out.println("Original Array: " + Arrays.toString(arr));

        // Step 2: Reverse array
        reverse(arr);

        // Print reversed array
        System.out.println("Reversed Array: " + Arrays.toString(arr));
    }
}
