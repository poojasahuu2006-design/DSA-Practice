public class perfectno {
    public void  Perfect_number(int num){
      int number=0;
      int originalnum=num;
      for(int i=1;i<num;i++){
        if (num%i==0){
         number=number+i;
        }
    }
      if( originalnum==number){
      System.out.println("true");
      }
      else{
        System.out.println("false");
      }
    
    }

    public static void main(String[] args) {
        perfectno obj =new perfectno();
        obj.Perfect_number(5);
    }
}
