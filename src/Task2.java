import java.util.Scanner;

public class Task2 {
    static int calls = 0;

    public static int findMax(int[] arr, int index) {
        calls++;
        if (index == arr.length - 1) {
            return arr[index];
        }
        int maxOfRest = findMax(arr, index + 1);
        return Math.max(arr[index], maxOfRest);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Error: array must have at least 1 element.");
            return;
        }

        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        calls = 0;
        int result = findMax(arr, 0);
        System.out.println("Max: " + result);
        System.out.println("Calls: " + calls);
    }
}
