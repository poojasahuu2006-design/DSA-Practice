import java.util.Scanner;

public class move_zero_to_the_end {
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
        System.out.println("After moving all the zero at the end");
        for(int i=0;i<n;i++){
            if(arr[i]==0){
                arr[i]=arr[i-1];
            }
            
        }
        
    }
    
}
