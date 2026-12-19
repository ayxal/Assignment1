import java.util.Scanner;

public class Task4 {

    public static long G(int n, long p, long q, long[] calls) {
        calls[0]++;

        if (n == 0) {
            return p;
        }

        if (n == 1) {
            return q;
        }

        return G(n - 1, p, q, calls)
                + G(n - 2, p, q, calls);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long p = scanner.nextLong();
        long q = scanner.nextLong();
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
            return;
        }

        long[] calls = {0};

        long result = G(n, p, q, calls);

        System.out.println("Result: " + result);
        System.out.println("Calls: " + calls[0]);
    }
}