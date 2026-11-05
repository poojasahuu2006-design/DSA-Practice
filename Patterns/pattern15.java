public class pattern15{
    public void patternlogic(int n){
    for(int i=1;i<=n;i++){
            char ch='A';
            for(int j=n;j>=i;j--){
                System.out.print(ch+"");
                ch++;
            }
            System.out.println("  ");
        }
    }
    public static void main(String[] args) {
        pattern15 obj=new pattern15();
        obj.patternlogic(5);
        
    }
}