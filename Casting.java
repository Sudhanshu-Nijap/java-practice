public class Casting {
    public static void main(String[] args) {
        double price = 100.00;
        double finalprice = price + 18;

        int p = 100;

        // Error
        // int fp = p + 18.0;

        int fp = p + (int) 18.18; // converts 18.18 to 18 in int

        // constants
        final float PI = 3.14F;

        System.out.println(PI);
    }
}
