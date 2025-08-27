import java.util.Arrays;

public class SortingSearching {
    public static void main(String[] args) {
        // Step 1: Create an array
        int[] arr = {7, 2, 9, 4, 1};

        // Step 2: Sort using Arrays.sort()
        Arrays.sort(arr);

        // Step 3: Search for 4 using Arrays.binarySearch()
        int index = Arrays.binarySearch(arr, 4);

        // Step 4: Print results
        System.out.println("Sorted Array: " + Arrays.toString(arr));
        System.out.println("Index of 4: " + index);
    }
}
