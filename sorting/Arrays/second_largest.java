package Arrays;
import java.util.Scanner;
public class second_largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
     //edge cases
        if (n < 2) {
            System.out.println("At least 2 elements are required.");
            return;
        }

        int arr[] = new int[n];
         System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int large = arr[0];
        int second_largest = Integer.MIN_VALUE;
        boolean found = false;
        for (int i = 1; i < n; i++) {
            if (arr[i] > large) {
                second_largest = large;
                large = arr[i];
                found = true;
            }
            else if (arr[i] > second_largest && arr[i] < large) {
                second_largest = arr[i];
                found = true;
            }
        }
        if (found) {
            System.out.println("Second largest element is: " + second_largest);
        }
        else {
            System.out.println("No distinct second largest element exists.");
        }

       
    }
}
