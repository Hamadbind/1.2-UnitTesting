
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class Collatz {

    // Returns the Collatz sequence as a list
    public static List<Integer> sequence(int n) {
        List<Integer> seq = new ArrayList<>();
        if (n < 1) return seq; // return empty list for invalid input

        seq.add(n);
        while (n > 1) {
            if (n % 2 == 0)
                n = n / 2;
            else
                n = 3 * n + 1;
            seq.add(n);
        }
        return seq;
    }

    // Main method: repeatedly asks for input and prints the sequence
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a natural number: ");
            if (!sc.hasNextInt()) break;
            int n = sc.nextInt();
            if (n < 1) break;
            System.out.println("Collatz sequence: " + sequence(n));
        }

        sc.close();
    }
}