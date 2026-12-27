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
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter the number of rotation:");
        int k=sc.nextInt();
        k=k%n;
        for(int j=0;j<k;j++){
            int first=arr[0];
        for(int i = 1; i < n; i++) {
            arr[i-1] = arr[i];
        }
        arr[n-1] = first;
    }
        System.out.println("The left rotated array is:");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
       
    }
}
