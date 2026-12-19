import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] p = new int[n];
        int[] t = new int[n];

        for (int i = 0; i < n; i++) {
            p[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            t[i] = sc.nextInt();
        }

        long ans = 0;
        long prev = 0;

        for (int i = 0; i < n; i++) {
            long curr = (long) p[i] - t[i];

            if (curr > prev) {
                ans += curr - prev;
            } else if (curr < prev) {
                ans += prev - curr;
            }

            prev = curr;
        }

        System.out.println(ans);
        sc.close();
    }
}