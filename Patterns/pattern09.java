public class pattern09 {
    public void patternlogic(int n) {

        for(int i = 0; i <n; i++) {

            // Spaces
            for(int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }

            // Stars
            for(int j = 0; j < 2 * i + 1; j++) {
                System.out.print("*");
            }

            // Spaces
            for(int j = 0; j < n - i - 1; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
        
         for(int i = 1; i <n; i++) {
          // Spaces
            for(int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            // Stars
            for(int j = 0; j < 2 * (n - i) - 1; j++) {
                System.out.print("*");
            }

           // Spaces 
            for(int j = 0; j < i; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }

            
    }

    public static void main(String[] args) {
        pattern09 obj = new pattern09();
        obj.patternlogic(5);
    }
}
