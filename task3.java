import java.util.Scanner;

public class task3 {
    static int calls1 = 0;
    static int calls2 = 0;

    public static int power1(int a, int n, int m) {
        calls1++;
        if (m == 1) {
            return 0;
        }
        if (n == 0) {
            return 1 % m;
        }
        int base = ((a % m) + m) % m;
        return (base * power1(base, n - 1, m)) % m;
    }

    public static int power2(int a, int n, int m) {
        calls2++;
        if (m == 1) {
            return 0;
        }
        if (n == 0) {
            return 1 % m;
        }
        int base = ((a % m) + m) % m;
        int half = power2(base, n / 2, m);
        int res = (half * half) % m;
        if (n % 2 != 0) {
            res = (res * base) % m;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            return;
        }
        int a = sc.nextInt();
        int n = sc.nextInt();
        int m = sc.nextInt();

        if (n < 0 || m <= 0) {
            System.out.println("Wrong input");
            return;
        }

        calls1 = 0;
        int res1 = power1(a, n, m);
        System.out.println(res1);
        System.out.println("calls1 = " + calls1);

        calls2 = 0;
        int res2 = power2(a, n, m);
        System.out.println(res2);
        System.out.println("calls2 = " + calls2);
    }
}
