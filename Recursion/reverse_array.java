
import java.util.Arrays;

public class reverse_array {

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

        reverse_array obj = new reverse_array();

        obj.array_elements(0, arr.length - 1, arr);

        System.out.println(Arrays.toString(arr));
    }
}
