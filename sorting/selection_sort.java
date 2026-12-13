import java.util.Scanner;
public class selection_sort {
    public static void Select(n,arr){
      for(int i=0;i<n;i++){
        int arr[minIndex]=i;
        for(int j=0;j<n-1;j++){
           if(arr[j]<arr[minIndex]){
            arr[minIndex]=j;
        }
            int temp=arr[i];
            arr[i]=arr[minIndex];
            arr[minIndex]=temp;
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
       Select(n, arr);
        System.out.println("Array elements are:");
       for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
     }
    
      }

