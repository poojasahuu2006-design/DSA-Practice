import java.util.Scanner;

public class consecutive_ones {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
       System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
    System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int count=0;
        int maxcount=0;
        for (int i=0;i<n;i++){
            if(arr[i]==1){
                count++;
            }
            else{
                count=0;
            }
            maxcount = Math.max(count, maxcount);

        }
        System.out.println("The maximum count of consecutive ones is:" +maxcount);
    }
    
}
