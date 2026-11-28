import java.util.Scanner;

public class reverse_string {
    public String  string_char(int i,String str){
    //base condition
     if(i<0){
        return "";
     }
     return str.charAt(i)+string_char(i-1,str);
     
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        reverse_string obj=new  reverse_string();
        String str="hello";
        System.out.println("The reverse of the string is  :");
       System.out.println(obj.string_char(str.length() - 1, str));
    }
    
}

