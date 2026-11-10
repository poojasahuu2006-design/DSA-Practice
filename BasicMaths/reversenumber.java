public class reversenumber {
    public void reverse(int n){
        int sum=0;
        int originalnum=n;
        while(n>0){
            int digit=n%10;
            sum=sum*10+digit;
            n=n/10;
        }
        if(originalnum==n){
            System.err.println("true");
        }
        else{
            System.err.println("false");
        }
    }
    public static void main(String[] args) {
        reversenumber obj=new reversenumber();
        obj.reverse(121);
    }
}
