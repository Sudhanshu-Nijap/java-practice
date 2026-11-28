public class StringType {
    public static void main(String[] args) {
        // Primitive
        long phone = 123456789000L;
        float pi = 3.14F;
        char letter = 'g';
        boolean isAdult = true;

        // Non-primitive
        String name = "Sudhu";
        String gf = new String("Aarya");

        // length
        System.out.println(name.length());

        // concat
        String first = "Sudhanshu";
        String last = "Nijap";

        String fullname = first + " " + last;
        // String fullname = first.concat(last);
        System.out.println(fullname);

        // charAt
        char character = name.charAt(2);
        System.out.println(character);

        // replace
        String newFirst = first.replace('u', 'a');
        System.out.println(newFirst);

        // substring
        String part = first.substring(0, 2);
        System.out.println(part);
    }
}