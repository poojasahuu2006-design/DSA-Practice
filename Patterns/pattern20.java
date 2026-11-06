public class pattern20 {
    public void patternlogic(int n) {
       
        //upper part
        for(int i = 1; i <=n; i++) {

            // Star
            for(int j = 1; j <=i; j++) {
                System.out.print("*");
            }

            // Space
           for(int j = 1; j <= (2*n-2*i); j++) {
                System.out.print(" ");
            }

            // Star
            for(int j = 1; j <=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //lower part
        
        for(int i = 1; i < n; i++) {

            // Star
            for(int j = 0; j < n-i; j++) {
                System.out.print("*");
            }

           // Space
            for(int j = 0; j < 2*i; j++) {
                System.out.print(" ");
            }

           // Star
            for(int j = 0; j <n-i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public static void main(String[] args) {
        pattern20 obj = new pattern20();
        obj.patternlogic(5);
    }
}