import java.util.*;
public class linearsearch{
    public static void main(String[] args){
     int arr[]={8,1,4,9,10};
     Scanner sc=new Scanner(System.in);
     int target=sc.nextInt();
     for (int i=0;i<arr.length;i++){
        if(arr[i]==target){
         System.out.println("The target value is placed at this index:" +i);
        }
    }
    }
}