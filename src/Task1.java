import java.util.Scanner;

public class Task1 {
    static int calls = 0;

    public static long sumDigits(long n, int b) {
        calls++;
        if (n == 0) {
            return 0;
        }
        return (n % b) + sumDigits(n / b, b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n and base b: ");
        long n = sc.nextLong();
        int b = sc.nextInt();

        if (b < 2) {
            System.out.println("Error: base must be >= 2.");
            return;
        }

        calls = 0;
        long result = sumDigits(Math.abs(n), b);
        System.out.println("Sum of digits: " + result);
        System.out.println("Calls: " + calls);
    }
}