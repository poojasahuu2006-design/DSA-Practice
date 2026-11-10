public class countofdigits {
    public void count(int n){
     int count=0;
     while(n>0){
      n=n/10;
       count++;
      
     }
     System.out.println("The count of all digits in a number is :" +count);
    }
    public static void main(String[] args) {
        countofdigits obj=new countofdigits();
        obj.count(12345);
    }
}
