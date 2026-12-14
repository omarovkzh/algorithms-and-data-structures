import java.util.Scanner;

/**
 * Task 1. Sum of the digits of n written in base b (recursive, no loops).
 * Input:  n b      Output: sum (calls: k)
 */
public class Task1 {
    static long calls = 0;

    // sum of digits of |n| in base b; works for negative n and for Long.MIN_VALUE
    static long digitSum(long n, long base) {
        calls++;
        if (n == 0) return 0;                       // base case: no digits left
        return Math.abs(n % base) + digitSum(n / base, base);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextLong()) {
            System.out.println("Error: n must be an integer");
            return;
        }
        long n = sc.nextLong();
        if (!sc.hasNextLong()) {
            System.out.println("Error: base b must be an integer");
            return;
        }
        long base = sc.nextLong();
        if (base < 2) {
            System.out.println("Error: base must be at least 2");
            return;
        }
        long result = digitSum(n, base);
        System.out.println(result + " (calls: " + calls + ")");
    }
}
