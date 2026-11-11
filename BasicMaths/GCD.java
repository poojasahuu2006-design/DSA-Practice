public class GCD {
    public void largest_common_divisor(int n1,int n2){
        int gcd=1;
        for(int i=1;i<=n1;i++){
            
            if(n1%i==0 && n2%i==0){
               gcd=i;
            }
        
    }
    System.out.println("The GCD of given n1 and n2 is :"+gcd);
     
    }
    public static void main(String[] args) {
      GCD obj=new GCD();
        obj.largest_common_divisor(12,18);
    }
}
