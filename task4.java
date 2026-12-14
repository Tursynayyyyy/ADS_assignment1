import java.util.Scanner;

public class task4 {
    static int calls = 0;

    static int g(int n, int p, int q) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return Math.addExact(g(n - 1, p, q), g(n - 2, p, q));
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter p q n: ");

        if (!in.hasNextInt()) { System.out.println("Wrong Input"); return; }
        int p = in.nextInt();

        if (!in.hasNextInt()) { System.out.println("Wrong Input"); return; }
        int q = in.nextInt();

        if (!in.hasNextInt()) { System.out.println("Wrong Input"); return; }
        int n = in.nextInt();

        if (n <=1 || n > 40) {
            System.out.println("Wrong Input");
            return;
        }

        try {
            System.out.println(g(n, p, q) + " (calls: " + calls + ")");
        } catch (ArithmeticException e) {
            System.out.println("Error: the result does not fit in int");
        }
    }
}
