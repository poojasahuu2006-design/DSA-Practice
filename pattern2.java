public class pattern2{
    public void patternlogic(int n){

        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        pattern2 obj=new pattern2();
        obj.patternlogic(5);
        
    }
}


