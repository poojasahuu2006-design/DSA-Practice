import java.util.*;
public class Bubble_sort {
   public static void Sort(int n, int [] arr){
   
       for(int i=0;i<n-1;i++){
        boolean swapped = false;
         for (int j=0;j<n-i-1;j++){
             
            if(arr[j]>arr[j+1]){
              int temp=arr[j];
              arr[j]=arr[j+1];
              arr[j+1]=temp;
              swapped=true;
            }
          
         }
          if(swapped == false) {
            break;
            }
       }

   }
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
       Sort(n, arr);
        System.out.println("Array elements are:");

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
     }
    
}
