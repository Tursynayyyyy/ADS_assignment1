import java.util.Scanner;

public class task7 {
    static int calls = 0;
    static int count = 0;


    static void subsets(int next, int n, int k, String chosen) {
        calls++;
        if (k == 0) {
            System.out.print("{" + chosen + "} ");
            count++;
            return;
        }
        if (next > n) return;
        String withNext = chosen.isEmpty() ? "" + next : chosen + "," + next;
        subsets(next + 1, n, k - 1, withNext);
        subsets(next + 1, n, k, chosen);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter n and k: ");
        if (!in.hasNextInt()) { System.out.println("Wrong Input"); return; }
        int n = in.nextInt();
        if (!in.hasNextInt()) { System.out.println("Wrong Input"); return; }
        int k = in.nextInt();
        if (n < 0 || n > 20) { System.out.println("Wrong Input"); return; }
        if (k < 0) { System.out.println("Wrong Input"); return; }
        if (k <= n) subsets(1, n, k, "");
        System.out.println();
        System.out.println(count + " subsets (calls: " + calls + ")");
    }
}
