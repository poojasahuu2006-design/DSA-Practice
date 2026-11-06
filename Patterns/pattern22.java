public class pattern22 {

    public void patternlogic(int n) {

        for(int i = 0; i < 2*n-1; i++) {

            for(int j = 0; j < 2*n-1; j++) {

                int top = i;
                int left = j;
                int bottom = (2*n-2)-i;
                int right = (2*n-2)-j;

                int min = Math.min(Math.min(top,bottom),
                                   Math.min(left,right));

                System.out.print((n-min) + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        pattern22 obj = new pattern22();
        obj.patternlogic(5);
    }
}