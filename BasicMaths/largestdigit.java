public class largestdigit {
    public void large(int n){
        int largest=0;
         while(n>0){
            int digit =n;
            digit=n%10;
            if(digit>largest){
             largest=digit;
            }
            n=n/10;
    }
    System.out.println("The largest number is :" +largest);
}
    public static void main(String[] args) {
        largestdigit obj=new largestdigit();
        obj.large(345921);
    }
}
