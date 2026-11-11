public class LCM {
    public void smallest_common_divisor(int n1,int n2){
       int i = 1;
    while(true){
    if(i%n1==0 && i%n2==0){
        System.out.println("The LCM of given n1 and n2 is :"+i);
        break;
    }
    i++;
}
}
    public static void main(String[] args) {
      LCM obj=new LCM();
        obj.smallest_common_divisor(12,18);
    }
}
