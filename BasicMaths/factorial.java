public class factorial {
    public void factorialofnumber(int n){
        int fact=1;
    for(int i=1;i<=n;i++){
        fact=fact*i;
    }
    System.out.println("The factorial of a given number is :"+fact);
    }

    public static void main(String[] args) {
        factorial obj =new factorial();
        obj.factorialofnumber(4);
    }
}
