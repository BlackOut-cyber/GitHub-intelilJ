import java.util.Scanner;

public class Task6 {
    static int calls = 0;
    static long moves = 0;

    public static void hanoi(int n, char from, char to, char aux) {
        calls++;
        if (n == 1) {
            moves++;
            System.out.println("disk 1: " + from + " -> " + to);
            return;
        }
        hanoi(n - 1, from, aux, to);
        moves++;
        System.out.println("disk " + n + ": " + from + " -> " + to);
        hanoi(n - 1, aux, to, from);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of disks n: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Error: n must be >= 0.");
            return;
        }
        if (n == 0) {
            System.out.println("Total moves: 0 (calls: 0)");
            return;
        }

        calls = 0;
        moves = 0;
        hanoi(n, 'A', 'C', 'B');
        System.out.println("Total moves: " + moves);
        System.out.println("Calls: " + calls);
    }
}