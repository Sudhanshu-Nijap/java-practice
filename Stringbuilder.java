import java.util.*;

public class Stringbuilder {

    public static void reverseString(StringBuilder str) {
    for (int i = 0; i < str.length() / 2; i++) {
        int front = i;
        int back = str.length() - 1 - i;

        char frontChar = str.charAt(front);
        char backChar = str.charAt(back);

        str.setCharAt(front, backChar);
        str.setCharAt(back, frontChar);
    }
}


    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Raj");
        // replace the R ->(into) T
        sb.setCharAt(0, 'T'); // Taj

        // insert text
        sb.insert(2, "ll"); // Tallj

        // delete text
        sb.delete(2, 4);

        // append
        sb.append("hello");

        System.out.println(sb.length());
        System.out.println(sb);
}

}



    