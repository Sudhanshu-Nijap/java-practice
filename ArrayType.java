import java.util.Arrays;

public class ArrayType {
    public static void main(String[] args) {
        String name = new String("Raj");

        // didnt know the values at declaration (fixed)
        int[] marks2 = new int[5];

        // know the values at declaration (fixed)
        int[] marks = { 10, 20, 30, 40, 50 };

        for (int i = 0; i < marks.length; i++) {
            // System.out.println(marks[i]);
            if (marks[i] == 40) {
                System.out.println(i);
            }
        }

        marks2[0] = 10;
        marks2[1] = 50;
        marks2[2] = 5;
        marks2[3] = 20;

        for (int i = 0; i < marks2.length; i++) {
            System.out.println(marks2[i]);

        }

        // to print whole array
        System.out.println(Arrays.toString(marks));

        // checks to arrays
        int[] a = { 1, 2, 3 };
        int[] b = { 1, 2, 7 };

        System.out.println(Arrays.equals(a, b));

        // 2d array
        int[][] newArray = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 7, 8, 9 }
        };

        System.out.println(Arrays.deepToString(newArray));

        int currSum = Integer.MIN_VALUE;
        int rowSum = 0;

        int r = newArray.length;
        int c = newArray[0].length;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                rowSum += newArray[i][j];
            }
            currSum = Math.max(currSum, rowSum);
            rowSum = 0;
        }

        System.out.println(currSum);

        for (int val : marks) {
            System.out.println(val);
        }

    }
}
