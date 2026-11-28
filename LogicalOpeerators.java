public class LogicalOpeerators {
    public static void main(String[] args) {
        int a = 80;
        int b = 60;

        if (a > 50 && b > 50) {
            System.out.println("Both satisfied");
        } else {
            System.out.println("Both not satisfied");
        }

        if (a < 50 || b < 50) {
            System.out.println("Any one or both satisfied");
        } else {
            System.out.println("Both not satisfied");
        }

        if (!(a < 50)) {
            System.out.println("More than 50");
        } else {
            System.out.println("Less than 50");
        }

        String n1 = "Raj";
        String n2 = "Raj";

        // if (n1 ==//n2) - bad practice for comparing strings

        if (n1.equals(n2)) // this is the best practice for comparing strings
        {
            System.out.println("both same name");
        } else {
            System.out.println("both have diffrent names");
        }

    }
}