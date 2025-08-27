import java.util.Arrays;

public class InitDemo {
    public static void main(String[] args) {
        // Dynamic initialization: size decided, values filled with squares of indices
        int[] dynamicArray = new int[5];
        for (int i = 0; i < dynamicArray.length; i++) {
            dynamicArray[i] = i * i; // square of index
        }

        // Static initialization
        int[] staticArray = {10, 20, 30, 40, 50};

        // Printing both arrays
        System.out.println("Dynamic Array (squares of indices): " + Arrays.toString(dynamicArray));
        System.out.println("Static Array: " + Arrays.toString(staticArray));
    }
}
