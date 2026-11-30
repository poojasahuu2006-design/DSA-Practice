import java.util.Scanner;

public class reverse_array{
    public void array_elements(int i,String array){
        if(i>=array.length()){
            return array;
        }
        array_elements(i+1, array);

             public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String  arr[]=["h","e","l","l","o"];
        System.out.println("The  reverse array elements is:");
        reverse_array obj=new reverse_array();
        obj.array_elements(0,array);

     }
}