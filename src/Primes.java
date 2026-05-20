import java.util.Scanner;

public class Primes {

    // Checks if the given number is prime
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Main method: repeatedly asks for input and prints result
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a natural number: ");
            if (!sc.hasNextInt()) break;
            int n = sc.nextInt();
            if (n < 1) break;
            System.out.println(n + " is prime? " + isPrime(n));
        }

        sc.close();
    }
}