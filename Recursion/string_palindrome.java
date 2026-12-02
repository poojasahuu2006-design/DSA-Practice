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
        String str="hello";
        System.out.println("The reverse of the string is  :");
      String check =(obj.string_char(str.length() - 1, str));
      if(check==str){
        System.out
      }
    }
}
