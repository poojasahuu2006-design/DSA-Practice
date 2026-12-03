import java.util.*;
public class digit_sum {
 // Calculate sum of all digits
    public static int digitSum(int num) {
       if (num == 0) {
            return 0;
        }
       int digit = num % 10;
       return digit + digitSum(num / 10);
    }
// Repeat until a single digit remains
    public static int addDigits(int num) {
       // Base condition
        if (num < 10) {
            return num;
        }
    return addDigits(digitSum(num));
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter the number:");
       int num = sc.nextInt();
       System.out.println("Final digit sum: " + addDigits(num));
       sc.close();
    }
}