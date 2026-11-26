import java.util.*;

public class sum_of_first_n_no {
    public void fun(int i, int sum, int n) {
    // Base case
        if (i > n) {
            System.out.println(sum);
            return;
        }

        fun(i + 1, sum + i, n);
    }

    public static void main(String[] args) {
    // Create a Scanner object to read input
        Scanner sc = new Scanner(System.in);

        sum_of_first_n_no obj = new sum_of_first_n_no();
    // Read the value of n from the user
       System.out.println("Enter the value of n: ");
        int n = sc.nextInt();
        System.out.println("The sum of first " + n + " natural numbers is: ");
        obj.fun(1, 0, n);
    }
}