import java.util.Arrays;

public class SelectionSort {

    public static void printArr(int[] arr) {
        System.out.println(Arrays.toString(arr));
    }

    public static void main(String[] args) {
        int[] arr = { 10, 90, 35, 20, 5, 60 };
        for (int i = 0; i < arr.length; i++) {
            int minInd = -1;
            int minEle = Integer.MAX_VALUE;
            for (int j = i; j < arr.length; j++) {
                if (arr[j] < minEle) {
                    minInd = j;
                    minEle = arr[j];
                }
            }

            // swap
            int temp = arr[minInd];
            arr[minInd] = arr[i];
            arr[i] = temp;
        }

        printArr(arr);
    }
}
