import java.math.BigInteger;
import java.util.Scanner;

/**
 * Task 3. a^n mod m, two recursive versions.
 *   slow: a^n = a * a^(n-1)            -> n + 1 calls, recursion depth n
 *   fast: a^n = (a^(n/2))^2 (* a if n is odd) -> about log2(n) + 2 calls
 * Input: a n m     Output: both results with the number of calls
 */
public class Task3 {
    static long callsSlow = 0;
    static long callsFast = 0;

    // (x * y) mod m without overflow, for any long values
    static long mulMod(long x, long y, long m) {
        return BigInteger.valueOf(x).multiply(BigInteger.valueOf(y))
                .mod(BigInteger.valueOf(m)).longValue();
    }

    // a must already be reduced to 0..m-1
    static long powSlow(long a, long n, long m) {
        callsSlow++;
        if (n == 0) return 1 % m;                   // 1 % m handles m = 1
        return mulMod(a, powSlow(a, n - 1, m), m);
    }

    static long powFast(long a, long n, long m) {
        callsFast++;
        if (n == 0) return 1 % m;
        long half = powFast(a, n / 2, m);           // one recursive call only
        long result = mulMod(half, half, m);
        if (n % 2 == 1) result = mulMod(result, a, m);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) {
            System.out.println("Error: a must be an integer");
            return;
        }
        long a = sc.nextLong();
        if (!sc.hasNextLong()) {
            System.out.println("Error: n must be an integer");
            return;
        }
        long n = sc.nextLong();
        if (!sc.hasNextLong()) {
            System.out.println("Error: m must be an integer");
            return;
        }
        long m = sc.nextLong();
        if (n < 0) {
            System.out.println("Error: n must be non-negative");
            return;
        }
        if (m <= 0) {
            System.out.println("Error: m must be positive");
            return;
        }
        a = Math.floorMod(a, m);                    // also fixes negative a

        long fast = powFast(a, n, m);
        System.out.println("fast: " + fast + " (calls: " + callsFast + ")");
        try {
            long slow = powSlow(a, n, m);
            System.out.println("slow: " + slow + " (calls: " + callsSlow + ")");
        } catch (StackOverflowError e) {
            System.out.println("slow: StackOverflowError after " + callsSlow
                    + " nested calls, recursion depth n = " + n + " is too big for the call stack");
        }
    }
}
