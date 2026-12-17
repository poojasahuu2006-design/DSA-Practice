
import java.util.Scanner;

public class recurrsive_bubblesort {

    public static void Sort(int[] arr, int n) {

        // Base condition
        if (n <= 1) {
            return;
        }

        // Track whether swapping happens
        boolean swapped = false;

        // One pass of Bubble Sort
        for (int i = 0; i < n - 1; i++) {

            if (arr[i] > arr[i + 1]) {

                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;

                swapped = true;
            }
        }

        // If no swapping, array is already sorted
        if (swapped == false) {
            return;
        }

        // Recursive call
        Sort(arr, n - 1);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        Sort(arr, n);

        System.out.println("Sorted array:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
