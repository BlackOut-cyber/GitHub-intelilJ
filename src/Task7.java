import java.util.Scanner;

public class Task7 {
    static int calls = 0;

    public static void generateSubsets(int n, int k, int current, String subset) {
        calls++;
        if (k == 0) {
            System.out.println("{" + subset + "}");
            return;
        }
        if (current > n) {
            return;
        }

        String withCurrent = subset.isEmpty() ? "" + current : subset + "," + current;
        generateSubsets(n, k - 1, current + 1, withCurrent);
        generateSubsets(n, k, current + 1, subset);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n and k: ");
        int n = sc.nextInt();
        int k = sc.nextInt();

        if (n < 0 || k < 0) {
            System.out.println("Error: n and k must be >= 0.");
            return;
        }
        if (k > n) {
            System.out.println("No subsets (k > n). Calls: 0");
            return;
        }

        calls = 0;
        generateSubsets(n, k, 1, "");
        System.out.println("Calls: " + calls);
    }
}