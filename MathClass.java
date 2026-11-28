import java.util.Scanner;

public class MathClass {
    public static void main(String[] args) {
        int max = Math.max(5, 6);
        System.out.println(max);

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age:");
        int age = Integer.parseInt(sc.nextLine());

        System.out.println("Enter name:");
        String name = sc.nextLine();

        System.out.println("Enter your cgpa: ");
        float cgpa = Float.parseFloat(sc.nextLine());

        System.out.println("Name: " + name + ", Age: " + age + ", CGPA: " + cgpa);

    }
}
