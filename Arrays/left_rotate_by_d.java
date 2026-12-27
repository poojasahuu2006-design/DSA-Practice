import java.util.Scanner;

public class left_rotate_by_d {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        if(n <= 0) {
            System.out.println("Invalid array size");
            return;
        }
        int arr[] = new int[n];
        System.out.println("Enter array elements:");
        // Take array input
        int k=sc.nextInt();
        int left=n%k;
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
       
        for(int i = 1; i < n; i++) {
            arr[i-1] = arr[i];
        }
        arr[n-1] = left;
        System.out.println("The left rotated array is:");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
       
    }
}
