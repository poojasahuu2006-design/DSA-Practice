public class pattern17 {

    public void patternlogic(int n) {

        for(int i = 1; i <= n; i++) {

            // Spaces
            for(int j = 0; j < n - i; j++) {
                System.out.print(" ");
            }

            // Characters
            char ch = 'A';
            int breakpoint = (2 * i - 1) / 2;

            for(int j = 1; j <= 2 * i - 1; j++) {

                System.out.print(ch);

                if(j <= breakpoint) {
                    ch++;
                } else {
                    ch--;
                }
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern17 obj = new pattern17();
        obj.patternlogic(5);
    }
}