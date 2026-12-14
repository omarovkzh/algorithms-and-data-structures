import java.util.Scanner;

/**
 * Task 4. G(0) = p, G(1) = q, G(n) = G(n-1) + G(n-2).
 * g()      : plain recursion, no stored results (exponential number of calls)
 * gPair()  : faster version, returns the pair (G(n), G(n+1)) - n + 1 calls
 * Input: p q n  (also accepted as "p=0 q=1 n=10")   Output: G(n) (calls: k)
 */
public class Task4 {
    static long calls = 0;
    static long callsFast = 0;
    static final int SLOW_LIMIT = 40;               // 40 already needs ~3.3e8 calls

    static long g(long p, long q, int n) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return Math.addExact(g(p, q, n - 1), g(p, q, n - 2));
    }

    // returns {G(n), G(n+1)}
    static long[] gPair(long p, long q, int n) {
        callsFast++;
        if (n == 0) return new long[]{p, q};
        long[] prev = gPair(p, q, n - 1);           // {G(n-1), G(n)}
        return new long[]{prev[1], Math.addExact(prev[0], prev[1])};
    }

    // "p=0" -> 0, "10" -> 10
    static long parse(String token) {
        int eq = token.indexOf('=');
        return Long.parseLong(eq >= 0 ? token.substring(eq + 1) : token);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long p, q, nValue;
        try {
            p = parse(sc.next());
            q = parse(sc.next());
            nValue = parse(sc.next());
        } catch (RuntimeException e) {
            System.out.println("Error: expected three integers p q n");
            return;
        }
        if (nValue < 0) {
            System.out.println("Error: n must be non-negative");
            return;
        }
        try {
            if (nValue > SLOW_LIMIT) {
                // plain recursion would need about 1.6^n calls, switch to the fast version
                long result = gPair(p, q, (int) Math.min(nValue, Integer.MAX_VALUE))[0];
                System.out.println(result + " (calls: " + callsFast + ", fast version: n > " + SLOW_LIMIT
                        + " is too big for plain recursion)");
            } else {
                long result = g(p, q, (int) nValue);
                System.out.println(result + " (calls: " + calls + ")");
            }
        } catch (ArithmeticException e) {
            System.out.println("Error: the result does not fit into long (overflow)");
        } catch (StackOverflowError e) {
            System.out.println("Error: n = " + nValue + " is too deep for the call stack");
        }
    }
}
