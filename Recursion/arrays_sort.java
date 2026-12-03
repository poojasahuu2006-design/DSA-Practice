import java.util.*;
public class arrays_sort {
    public static boolean Arrays(int [] arr,int i){
        //base condition
        if(i>=arr.length-1){
            return true ;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
       return Arrays(arr,i+1);

    }

    public static void main(String[] args) {
         int arr[]={1,2,4,7,5};
         arrays_sort obj =new arrays_sort();
         System.out.println(obj.Arrays(arr,0));
    }
    
}
