public class prime_no {
    public void  Prime_number(int num){
      int count=0;
      //check condition for num=1
      if(num<=1){
        System.out.println("false");
        return;
      }
      //for prime number 
     for(int i=2;i<=Math.sqrt(num);i++){
      if(num%i==0){
         count=count+1;
      }

     }
     if(count==0){
      System.out.println("true");
     }
     else{
      System.out.println("false");
     }
    }
    public static void main(String[] args) {
        prime_no obj =new prime_no();
        obj.Prime_number(7);
    }
}
