public class pattern18 {

    public void patternlogic(int n) {

        for(int i = 1; i <= n; i++) {

            char ch = (char) ('A' + n - i);

            for(int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++;
            }

            System.out.println( );
        }
    }

    public static void main(String[] args) {
        pattern18 obj = new pattern18();
        obj.patternlogic(5);
    }
}