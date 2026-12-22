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
        int second_largest=Integer.MIN_VALUE;
        if(n>=2){
          int large=arr[0];
        
        for(int i=1;i<n ;i++){
           if(arr[i]>large){
            second_largest=large;
            large=arr[i];
               
            }
            else if(arr[i]>second_largest && arr[i]<large){
                second_largest=arr[i];
            }
            
        }

        }
        
         System.out.println("The second_largest element is:" +second_largest);
      
}
}
