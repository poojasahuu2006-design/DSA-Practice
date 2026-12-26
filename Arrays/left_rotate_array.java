import java.util.Scanner;

public class left_rotate_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
    System.out.println("Enter array elements:");
        //take array input
    for (int i = 0; i < n; i++) {
    arr[i] = sc.nextInt();
    }
        if(n<=0){
            System.out.print("Array must have 2 elements to perform left rotate operation ");
        }
        if(n>0){
            int left=arr[0];
        for (int i = 1; i < n; i++) {
           arr[i-1] = arr[i];
        }
         arr[n-1]=left;
        }
     System.out.println("The left rotated array is :");
        for(int i = 0; i < n; i++) {
           System.out.print(arr[i] + " ");
        }
}
}
