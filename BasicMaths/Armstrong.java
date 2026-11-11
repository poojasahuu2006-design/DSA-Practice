public class Armstrong {
    public void  Armstrong_of_number(int n){
      int number=0;
      int originalnum=n;
      while(n>0){
        int digit=n;
        digit=n%10;
        digit=digit*digit*digit;
        number=number+digit;
        n=n/10;

      }
      if( originalnum==number){
      System.out.println("true");
      }
      else{
        System.out.println("false");
      }
    }
    

    public static void main(String[] args) {
        Armstrong obj =new Armstrong();
        obj.Armstrong_of_number(121);
    }
}
