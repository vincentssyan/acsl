import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String s = sc.next();

        long[] left = new long[n];
        long[] right = new long[n];

        // Count consecutive opposite-breed cows to the left
        for (int i = 1; i < n; i++) {
            if (s.charAt(i - 1) != s.charAt(i)) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Count consecutive opposite-breed cows to the right
        for (int i = n - 2; i >= 0; i--) {
            if (s.charAt(i + 1) != s.charAt(i)) {
                right[i] = right[i + 1] + 1;
            }
        }

        long ans = 0;

        // Count lonely photos
        for (int i = 0; i < n; i++) {
            ans += left[i] * right[i];
        }

        System.out.println(ans);

        sc.close();
    }
}