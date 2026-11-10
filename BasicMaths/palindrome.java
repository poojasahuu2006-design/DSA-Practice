public class palindrome {
    public void reverse(int n){
        int sum=0;
        int originalnum=n;
        while(n>0){
            int digit=n%10;
            sum=sum*10+digit;
            n=n/10;
        }
        if(originalnum==sum){
            System.err.println("true");
        }
        else{
            System.err.println("false");
        }
    }
    public static void main(String[] args) {
        palindrome obj=new palindrome();
        obj.reverse(123);
    }
}
