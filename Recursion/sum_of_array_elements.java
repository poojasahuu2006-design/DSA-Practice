import java.util.Scanner;

public class sum_of_array_elements{
    public void sum_elements(int i,int sum,int array[]){
        //base condition
        if(i>=array.length){
            System.out.println(sum);
            return;
        }
       sum_elements(i+1,sum+array[i],array);
    }
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    sum_of_array_elements obj=new sum_of_array_elements();
    int array[]={3,4,8,1};
    System.out.println("The sum Of the array elements is :");
    obj.sum_elements(0,0,array);
}  
}