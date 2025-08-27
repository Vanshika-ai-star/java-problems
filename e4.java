import java.util.Arrays;

public class PrimeArray {
    // Step 1: prime check method
    static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // Step 2: generate array of first n primes
    static int[] generatePrimes(int n) {
        int[] primes = new int[n];
        int count = 0;
        int num = 2;

        while (count < n) {
            if (isPrime(num)) {
                primes[count] = num;
                count++;
            }
            num++;
        }
        return primes;
    }

    // Step 3: main method
    public static void main(String[] args) {
        int n = 10; // Example: get first 10 primes
        int[] primeArray = generatePrimes(n);
        System.out.println("First " + n + " primes: " + Arrays.toString(primeArray));
    }
}
