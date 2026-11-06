public class pattern01 {
    public void patternlogic(int n){

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    public static void main(String[] args) {
        pattern01 obj=new pattern01();
        obj.patternlogic(5);
        
    }
}


