public class pattern4{
    public void patternlogic(int n){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i);
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        pattern4 obj=new pattern4();
        obj.patternlogic(5);
        
    }
}


