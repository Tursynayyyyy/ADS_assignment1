import java.util.Scanner;
public class task6 {

    static int calls = 0;
    static int moves = 0;

    static void hanoi(int n, char from, char to, char helper) {
        calls++;
        if (n == 0) return;
        hanoi(n - 1, from, helper, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;
        hanoi(n - 1, helper, to, from);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n: ");
        if (!in.hasNextInt()) { System.out.println("Error: n must be an integer"); return; }
        int n = in.nextInt();
        if (n < 0 || n > 20) { System.out.println("Error: n must be from 0 to 20"); return; }
        hanoi(n, 'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("calls: " + calls);
    }
}
