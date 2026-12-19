import java.util.Scanner;

public class Task1 {

    public static int digitSum(int n, int b, int[] calls) {
        calls[0]++;

        if (n == 0) {
            return 0;
        }

        return n % b + digitSum(n / b, b, calls);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int b = scanner.nextInt();

        int[] calls = {0};

        if (n < 0 || b < 2) {
            System.out.println("Invalid input");
            return;
        }

        int result = digitSum(n, b, calls);

        System.out.println("Result: " + result);
        System.out.println("Calls: " + calls[0]);
    }
}