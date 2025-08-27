public class ArrayOfStrings {
    
    // Method to check if a name exists in the array
    static boolean findName(String[] arr, String name) {
        for (String s : arr) {
            if (s.equalsIgnoreCase(name)) { // case-insensitive match
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // Step 1: Create an array of names
        String[] names = {"Alice", "Bob", "Charlie", "David", "Eva"};

        // Step 2: Test the method with different names
        System.out.println("Is 'Alice' in the array? " + findName(names, "Alice"));
        System.out.println("Is 'Eva' in the array? " + findName(names, "Eva"));
        System.out.println("Is 'John' in the array? " + findName(names, "John"));
    }
}
