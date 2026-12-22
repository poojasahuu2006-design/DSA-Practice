package Arrays;

import java.util.Scanner;
public class second_largest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
          System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements:");
       for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int large=arr[0];
        int second_largest;
        for(int i=0;i<arr.length;i++){
            if(large<arr[i]){
                large=arr[i];
                if(arr[i+1]>arr[i] && arr[i]<large){
                 second_largest=arr[i];
                }
               
            }
            
        }
         System.out.println("The second_largest element is:" +second_largest);
      
}
}
