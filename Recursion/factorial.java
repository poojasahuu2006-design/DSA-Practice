import java.util.*;

public class factorial {
    public void fact(int i,int fact,int n){
        //base condition
        if(i>n){
            System.out.println(fact);
            return;
        }
        fact(i+1,fact*i,n);

    }
     public static void main(String[] args) {
     factorial obj = new factorial();
      Scanner sc = new Scanner(System.in);
       System.out.println("Enter the number: ");
        int n = sc.nextInt();
        System.out.println("The factorial of a number is:");
        obj.fact(1,1,n);
     }
}
