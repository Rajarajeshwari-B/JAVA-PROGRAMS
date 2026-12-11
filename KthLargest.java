import java.util.*;

public class KthLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();


        Arrays.sort(arr);

        int kthLargest = arr[n - k];

        System.out.println("Kth Largest Element: " + kthLargest);

        sc.close();
    }
}
