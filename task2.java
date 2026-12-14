import java.util.Scanner;
public class task2 {
    static long calls = 0;

    public static void readArray(Scanner sc, int[] a, int pos) {
        if (pos == a.length) {
            return;
        }
        a[pos] = sc.nextInt();
        readArray(sc, a, pos + 1);
    }

    public static int max(int[] a, int i) {
        calls++;
        if (i == 0) {
            return a[0];
        }
        int prevMax = max(a, i - 1);
        if (a[i] > prevMax) {
            return a[i];
        }
        return prevMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Wrong Input");
            return;
        }

        int[] a = new int[n];
        readArray(sc, a, 0);

        calls = 0;
        int result = max(a, n - 1);
        System.out.println(result);
        System.out.println("Calls: " + calls);
    }
}

