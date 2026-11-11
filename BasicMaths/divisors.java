import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
public class divisors {
    public void Divisors(int n){
        ArrayList<Integer> arr = new ArrayList<>();
    for(int i=1;i<=n;i++){
        if (n%i==0){
            arr.add(i);
            }
    }
        Collections.sort(arr);
        System.out.print(arr);
    
}
    public static void main(String[] args) {
      divisors obj=new divisors();
        obj.Divisors(12);
    }
}