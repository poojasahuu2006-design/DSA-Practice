import java.util.Scanner;

public class remove_duplicates {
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
        // Take array 
        
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int j=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=arr[j]){
            j++;
            arr[j]=arr[i];
            }
        }
         System.out.println("After removing all the duplicates");
          for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    
}
