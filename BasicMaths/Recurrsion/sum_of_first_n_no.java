package Recurrsion;
import java.util.*;
public class sum_of_first_n_no {
    public void fun(int i, int n){
    if(n<=1) return;
    return fun(i+1,n);
    }

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        sum_of_first_n_no obj=new sum_of_first_n_no();
       int n=sc.nextInt();
       obj.fun(1, n);
    }
}
