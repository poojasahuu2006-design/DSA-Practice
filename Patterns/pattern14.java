public class pattern14{
    public void patternlogic(int n){
    for(int i=1;i<=n;i++){
            char ch='A';
            for(int j=1;j<=i;j++){
                System.out.print(ch+"");
                ch++;
            }
            System.out.println("  ");
        }
    }
    public static void main(String[] args) {
        pattern14 obj=new pattern14();
        obj.patternlogic(5);
        
    }
}