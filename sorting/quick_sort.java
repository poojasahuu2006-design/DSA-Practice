import java.util.Scanner;

public class quick_sort {
    public static void Quick(int[] arr, int low, int high) {
         if (low < high) {
        int pivot = arr[high];
        public static int Partition(int[] arr, int low, int high) {

    int pivot = arr[high];
    int i = low - 1;

    for (int j = low; j < high; j++) {

        if (arr[j] < pivot) {
            i++;

            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }

    // Pivot ko correct position par place karna
    int temp = arr[i + 1];
    arr[i + 1] = arr[high];
    arr[high] = temp;

    return i + 1;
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
       Quick(n, arr);
        System.out.println("Array elements are:");
       for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
     }
    
}

