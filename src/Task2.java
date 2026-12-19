import java.util.Scanner;

public class Task2 {

    public static void readArray(Scanner scanner, int[] arr,
                                 int i, int[] calls) {
        calls[0]++;

        if (i == arr.length) {
            return;
        }

        arr[i] = scanner.nextInt();
        readArray(scanner, arr, i + 1, calls);
    }

    public static int findMax(int[] arr, int n, int[] calls) {
        calls[0]++;

        if (n == 1) {
            return arr[0];
        }

        int previousMax = findMax(arr, n - 1, calls);

        // Здесь нужно сравнить два числа
        return Math.max(previousMax, arr[n - 1]);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        int[] arr = new int[n];
        int[] readCalls = {0};
        int[] calls = {0};

        readArray(scanner, arr, 0, readCalls);

        int result = findMax(arr, n, calls);

        System.out.println("Result: " + result);
        System.out.println("Calls: " + calls[0]);
        System.out.println("Read calls: " + readCalls[0]);
    }
}
