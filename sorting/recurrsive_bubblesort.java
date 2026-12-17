import java.util.Scanner;
public static void bubbleSort(int[] arr, int n) {

    // 1. Base condition
    if (__________) {
        return;
    }

    // 2. One pass of Bubble Sort
    for (int i = 0; i < n - 1; i++) {

        if (arr[i] > arr[i + 1]) {

            int temp = arr[i];
            arr[i] = arr[i + 1];
            arr[i + 1] = temp;
        }
    }

    // 3. Recursive call
    ______________________;
}