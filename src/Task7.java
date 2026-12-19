import java.util.Scanner;

public class Task7 {

    public static void generate(int n, int open, int close,
                                String current, long[] calls,
                                long[] count) {
        calls[0]++;

        if (open == n && close == n) {
            System.out.println(current);
            count[0]++;
            return;
        }

        if (open < n) {
            generate(n, open + 1, close,
                    current + "(", calls, count);
        }

        if (close < open) {
            generate(n, open, close + 1,
                    current + ")", calls, count);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Invalid input");
            return;
        }

        long[] calls = {0};
        long[] count = {0};

        generate(n, 0, 0, "", calls, count);

        System.out.println("Total combinations: " + count[0]);
        System.out.println("Total calls: " + calls[0]);
    }
}