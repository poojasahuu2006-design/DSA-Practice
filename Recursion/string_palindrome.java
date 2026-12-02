import java.util.Scanner;
public class string_palindrome {
 public String  string_char(int i,String str){
    //base condition
     if(i<0){
        return "";
     }
     return str.charAt(i)+string_char(i-1,str);
     
     
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        string_palindrome obj=new  string_palindrome();
         System.out.println("Give your String:" );
        String str = sc.nextLine();
        String check =(obj.string_char(str.length() - 1, str));
    if(check.equals(str)){
        System.out.println("true");
        System.out.print("The reversed string is :"+check);
      }
      else{
         System.out.println("false");
         System.out.print("The reversed string is :"+check);
      }
    }
}
