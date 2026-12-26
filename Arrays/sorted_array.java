import java.util.Scanner;
public class sorted_array {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements:");
       for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        if(arr.length==1){
            System.out.println("array is sorted");
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i]<arr[i+1]){
                break;
            }
            
        }
        System.out.println("array is sorted");
        else{
            System.out.println("array is not sorted");
        }

    }
}
