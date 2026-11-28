import java.util.Arrays;

public class ExceptionEg {
    public static void main(String[] args) {
        int[] marks = { 1, 2, 3, 4, 5 };

        try {
            // System.out.println(Arrays.toString(marks));
            System.out.println(marks[7]);
        } catch (Exception exception) {
            //
            System.out.println("Index out of bound");
        }
        System.out.println("sudhanshu");
    }
}
