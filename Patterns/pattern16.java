public class pattern16{
    public void patternlogic(int n){
    for(int i=1;i<=n;i++){
            char ch = (char) ('A' + i - 1);
            for(int j=1;j<=i;j++){
               
                System.out.print(ch+"");
                
            }
            System.out.println("  ");
        }
    }
    public static void main(String[] args) {
        pattern16 obj=new pattern16();
        obj.patternlogic(5);
        
    }
}