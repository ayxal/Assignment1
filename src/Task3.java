import java.util.Scanner;

public class Task3 {

    public static long slowPower(long a, int n, long m, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return 1 % m;
        }

        return (a * slowPower(a, n - 1, m, calls)) % m;
    }

    public static long fastPower(long a, int n, long m, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return 1 % m;
        }

        long half = fastPower(a, n / 2, m, calls);
        long result = (half * half) % m;

        if (n % 2 != 0) {
            result = (result * a) % m;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        long a = scanner.nextInt();
        int n = scanner.nextInt();
        long m = scanner.nextInt();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input");
            return;
        }

        a = Math.floorMod(a, m);

        int[] slowCalls = {0};
        int[] fastCalls = {0};

        try {
            long slow = slowPower(a, n, m, slowCalls);
            System.out.println("Slow result: " + slow);
        } catch (StackOverflowError e) {
            System.out.println("Stack overflow");
        }

        System.out.println("Slow calls: " + slowCalls[0]);

        long fast = fastPower(a, n, m, fastCalls);

        System.out.println("Fast result: " + fast);
        System.out.println("Fast calls: " + fastCalls[0]);
    }
}