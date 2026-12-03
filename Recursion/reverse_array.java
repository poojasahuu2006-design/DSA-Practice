import java.util.Arrays;
public class reverse_array {
    public void array_elements(int i, int j, int [] arr) {
        // Base condition
        if (i >= j) {
            return;
        }
        // Swap elements
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        // Recursive call
        array_elements(i + 1, j - 1, arr);
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5};
       reverse_array obj = new reverse_array();
        obj.array_elements(0, arr.length - 1, arr);
       System.out.println(Arrays.toString(arr));
    }
}
