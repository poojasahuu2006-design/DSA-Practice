import java.util.*;
public class prime {
    public void primeno(int i,int num,int count){
        //base condition
        if(num<=1){
            System.out.println("false");
            return;
        }
        if(i>num/i){
        if(count==0){
         System.out.println("true");
        }
        else{
         System.out.println("false");
        }
        return;
      }

       if(num%i==0){
         count=count+1;
      }
      
      primeno(i+1,num,count);
        
    }
    public static void main(String[] args) {
        System.out.println("Enter the value of num:");
        Scanner sc =new Scanner(System.in);
        int num=sc.nextInt();
        prime obj=new prime();
        obj.primeno(2,num,0);
        }
}
