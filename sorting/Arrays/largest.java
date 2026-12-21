package Arrays;
import java.util.*;
public class largest{
    public static void main(String[] args) {
       int arr[] = {8, 1, 4, 9, 10};
       Scanner sc = new Scanner(System.in);
       System.out.println("Give your target:");
       int target = sc.nextInt();
        boolean found = false;
        //loop for search
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("Target found at index: " + i);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Target not found");
        }
    }
}
