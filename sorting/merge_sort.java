import java.util.*;
public class merge_sort {

    public static void MergeSort(int[] arr, int low, int high) {

        if (low<high) {
           int mid = low+(high-low)/2;

             // Divide left part
            MergeSort(arr, low, mid);

              // Divide right part
            MergeSort(arr, mid + 1, high);

            // Merge both sorted parts
            Merge(arr, low, mid, high);

        }
    }

     // 2. Merge two sorted parts
    public static void Merge(int[] arr, int low, int mid, int high) {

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