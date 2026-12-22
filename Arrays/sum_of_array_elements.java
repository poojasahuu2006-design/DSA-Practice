import java.util.Scanner;
public class sum_of_array_elements {
    public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements:");
       for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int sum=0;
        for(int i=0;i<n;i++){
         sum=sum+arr[i];
        }
        System.out.println("The sum of array elements is :" +sum);
    }
}
