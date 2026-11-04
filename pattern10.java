public class pattern10{
    public void patternlogic(int n){
 //upper part 
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    
//lower part
     for(int i=1;i<=n-1;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }

    public static void main(String[] args) {
        pattern10 obj=new pattern10();
        obj.patternlogic(5);
        
    }
}


