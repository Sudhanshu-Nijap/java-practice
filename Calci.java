import java.util.Scanner;

public class Calci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String op = sc.nextLine();
        int a = Integer.parseInt(sc.nextLine());
        int b = Integer.parseInt(sc.nextLine());

        switch (op) {
            case "+":
                System.out.print("ADD: ");
                System.out.println(a + b);
                break;
            case "-":
                System.out.println("SUB: ");
                System.out.println(a - b);
                break;
            case "*":
                System.out.println("MUL: ");
                System.out.println(a * b);
                break;
            case "/":
                System.out.println("DIV: " + a / b);
                System.out.println(a / b);
                break;
            default:
                System.out.println("Error");
        }
    }
}
