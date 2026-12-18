import java.util.Scanner;

public class Task3 {
    static int callsSlow = 0;
    static int callsFast = 0;

    public static long powerSlow(long a, long n, long m) {
        callsSlow++;
        if (n == 0) {
            return 1 % m;
        }
        return (a * powerSlow(a, n - 1, m)) % m;
    }

    public static long powerFast(long a, long n, long m) {
        callsFast++;
        if (n == 0) {
            return 1 % m;
        }
        long half = powerFast(a, n / 2, m);
        long res = (half * half) % m;
        if (n % 2 == 1) {
            res = (res * a) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a, n, m: ");
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        if (m <= 0 || n < 0) {
            System.out.println("Error: m must be > 0 and n must be >= 0.");
            return;
        }

        long base = ((a % m) + m) % m;

        callsSlow = 0;
        long resSlow = powerSlow(base, n, m);
        System.out.println("Slow result: " + resSlow + " (calls: " + callsSlow + ")");

        callsFast = 0;
        long resFast = powerFast(base, n, m);
        System.out.println("Fast result: " + resFast + " (calls: " + callsFast + ")");
    }
}