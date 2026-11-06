public class pattern03{
    public void patternlogic(int n){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        pattern03 obj=new pattern03();
        obj.patternlogic(5);
        
    }
}


