 public class inclusive_prime_range {
    public void  Prime_range(int num){
      int prime_count=0;

      for(int i=2;i<=num;i++){
        int count=0;
         for(int j=2;j<=Math.sqrt(i);j++){
         if(i%j==0){
         count=count+1;
      }
    }
    
      if(count==0){
        prime_count=prime_count+1;
      }

    }
          System.out.println("The Prime count of digits in a divisor of a number is :"+prime_count);
}
    public static void main(String[] args) {
        inclusive_prime_range obj =new inclusive_prime_range();
        obj.Prime_range(12);
    }
}
