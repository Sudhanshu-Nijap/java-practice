public class Loops {
    public static void main(String[] args) {
        // int i = 10;
        // while (i >= 1) {
        // System.out.println(i);
        // i -= 1;
        // }

        // int j = 10;
        // do {
        // System.out.println(j);
        // j -= 1;
        // } while (j >= 1);

        int i = 0;

        while (true) {
            if (i == 2) {
                i++;
                continue;
            }

            if (i == 5) {
                i++;
                continue;
            }

            if (i > 10) {
                break;
            }

            System.out.println(i);
            i++;
        }
    }
}
