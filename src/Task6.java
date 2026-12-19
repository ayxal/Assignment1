import java.util.Scanner;

public class Task6 {

    public static void hanoi(int n, char from, char to, char aux,
                             long[] calls, long[] moves, long[] disk3) {
        calls[0]++;

        if (n == 0) {
            return;
        }

        hanoi(n - 1, from, aux, to, calls, moves, disk3);

        System.out.println("disk " + n + ": " + from + " -> " + to);

        moves[0]++;

        if (n == 3) {
            disk3[0]++;
        }

        hanoi(n - 1, aux, to, from, calls, moves, disk3);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
            return;
        }

        long[] calls = {0};
        long[] moves = {0};
        long[] disk3 = {0};

        hanoi(n, 'A', 'C', 'B', calls, moves, disk3);

        System.out.println("Total moves: " + moves[0]);
        System.out.println("Total calls: " + calls[0]);
        System.out.println("Disk 3 moves: " + disk3[0]);
    }
}
