public class oddcountofdigits {
    public void count(int n){
     int count=0;
     while(n>0){
      int digits=n%10;
      if(digits%2!=0){
       count++;
      
      }
      n= n/10;
     }
     System.out.println("The count of all odd  digits in a number is :" +count);
    }
    public static void main(String[] args) {
        oddcountofdigits obj=new oddcountofdigits();
        obj.count(224);
    }
}
