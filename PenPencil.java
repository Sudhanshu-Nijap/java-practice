import java.util.Scanner;

public class PenPencil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // pen = 10, notebook = 40, pencil = 5
        System.out.print("Enter cash: ");
        int cash = Integer.parseInt(sc.nextLine());

        if (cash >= 5 && cash < 10) {
            System.out.println("You cannot buy anything");
        } else if (cash >= 10 && cash < 40) {
            System.out.println("You can buy Pen and Pensil");
        } else if (cash >= 40) {
            System.out.println("You can buy Pen, Pencil and Notebook");
        } else {
            System.out.println("You cannot Buy anything");
        }
    }
}
