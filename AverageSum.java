
import java.util.Scanner;

public class AverageSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int sum = 0;
        double average = 0;

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum = sum + arr[i];

             average = (double) sum / n;
        }

        System.out.println("Average of array elements: " + average);
    }
}
//time complexity: O(n)
//space complexity: O(n)