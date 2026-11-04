public class pattern8 {
    public void patternlogic(int n) {

        for(int i = 0; i < n; i++) {

            // Spaces
            for(int j = 0; j <= i; j++) {
                System.out.print(" ");
            }

            // Stars
            for(int j = 0; j < 2 * (n - i) - 1; j++) {
                System.out.print("*");
            }

           // Spaces
            for(int j = 0; j <= i; j++) {
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern8 obj = new pattern8();
        obj.patternlogic(5);
    }
}