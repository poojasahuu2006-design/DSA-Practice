public class pattern06{
    public void patternlogic(int n){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j);
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        pattern06 obj=new pattern06();
        obj.patternlogic(5);
        
    }
}