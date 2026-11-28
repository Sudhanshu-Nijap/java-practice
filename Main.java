import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4, 5 };

        int[] arr2 = new int[5];
        arr2[0] = 10;
        arr2[1] = 20;
        arr2[2] = 30;
        arr2[3] = 40;
        arr2[4] = 50;

        System.out.println(Arrays.toString(arr1));
        System.out.println(Arrays.toString(arr2));

        // Scanner sc = new Scanner(System.in);
        // int r = Integer.parseInt(sc.nextLine());
        // int c = Integer.parseInt(sc.nextLine());

        // int[][] arr = new int[r][c];

        // for (int i = 0; i < r; i++) {
        // for (int j = 0; j < c; j++) {
        // arr[i][j] = Integer.parseInt(sc.nextLine());
        // }
        // }

        // // System.out.println(Arrays.deepToString(arr));
        // for (int i = 0; i < r; i++) {
        // for (int j = 0; j < c; j++) {
        // System.out.println(arr[i][j] + " ");
        // }
        // System.out.println();
        // }

        String name = new String("Raj");
        String name2 = "Raj";
        for (int i = 0; i < name.length(); i++) {
            System.out.println(name.charAt(i));
        }

        // 1. str1 > str2 -> +ve value (means not same)
        // 2. str1 == str2 -> 0 (means same)
        // 3. str1 < str2 -> -ve value (means not same)
        if (name.compareTo(name2) == 0) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }

        if (name.equals(name2)) {
            System.out.println(true);
        } else {
            System.out.println(false);
        }

        System.out.println(name.substring(1, name.length()));
    }
}
