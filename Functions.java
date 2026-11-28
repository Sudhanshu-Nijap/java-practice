public class Functions {
    public static void printJava() {
        System.out.println("Hello");
    }

    public static int printAge(int age, String name) {
        return age;
    }

    public static void main(String[] args) {
        printJava();
        printJava();
        printJava();

        int age = printAge(21, "sudhu");
        System.out.println(age);
    }
}
