import java.util.Arrays;
public class Reverse_stringarray {
    public void array_elements(int i, int j, char[] arr) {
        // Base condition
        if (i >= j) {
            return;
        }
        // Swap elements
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
        // Recursive call
        array_elements(i + 1, j - 1, arr);
    }
    public static void main(String[] args) {
        char[] arr = {'h', 'e', 'l', 'l', 'o'};
        Reverse_stringarray obj = new Reverse_stringarray();
        obj.array_elements(0, arr.length - 1, arr);
        System.out.println(Arrays.toString(arr));
    }
}
