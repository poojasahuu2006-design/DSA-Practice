public class pattern05{
    public void patternlogic(int n){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        pattern05 obj=new pattern05();
        obj.patternlogic(5);
        
    }
}


