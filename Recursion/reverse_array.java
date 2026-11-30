import java.util.Scanner;

public class reverse_array{
    public void array_elements(int i,String[] arr){
        if(i<0){
            return;
        }
        //print array elements
        System.out.print(java.util.Arrays.toString(arr));
        //recurrsive call
        array_elements(i-1, arr);
    }

        public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String  arr[]={"h","e","l","l","o"};
        System.out.println("The  reverse array elements is:");
        reverse_array obj=new reverse_array();
        obj.array_elements(arr.length-1,arr);
        }
     
}