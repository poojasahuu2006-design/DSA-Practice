public class reversenumber {
    public void reverse(int n){
        int sum=0;
         while(n>0){
            int digit=n%10;
            sum=sum*10+digit;
            n=n/10;
        }
        System.out.println("The reverse of a number is :" +sum);

    }
    public static void main(String[] args) {
        reversenumber obj=new reversenumber();
        obj.reverse(12345);
    }
}
