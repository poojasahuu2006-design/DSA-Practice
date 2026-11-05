public class pattern11{
    public void patternlogic(int n){
        int start=1;
        for(int i=1;i<=n;i++){
            if (i%2==0){
                start = 0;
            }
            else{
                start=1;
            }
            for(int j=1;j<=i;j++){
                System.out.print(start);
                start=1-start;
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        pattern11 obj=new pattern11();
        obj.patternlogic(5);
        
    }
}


