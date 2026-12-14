import java.util.NoSuchElementException;
import java.util.Scanner;

/**
 * Task 2. Maximum of an array (recursive, no loops).
 * Divide and conquer: the recursion depth is log2(n), so even a huge array
 * cannot cause a StackOverflowError (a "one element at a time" recursion could).
 * Input: n, then n numbers.   Output: max (calls: k)
 */
public class Task2 {
    static long calls = 0;

    // maximum of a[lo..hi] (lo <= hi)
    static long maxOf(long[] a, int lo, int hi) {
        calls++;
        if (lo == hi) return a[lo];                 // base case: one element
        int mid = lo + (hi - lo) / 2;
        return Math.max(maxOf(a, lo, mid), maxOf(a, mid + 1, hi));
    }

    // reads a[lo..hi] from the keyboard in order, again without a loop
    static void readInto(long[] a, int lo, int hi, Scanner sc) {
        if (lo > hi) return;
        if (lo == hi) {
            a[lo] = sc.nextLong();
            return;
        }
        int mid = lo + (hi - lo) / 2;
        readInto(a, lo, mid, sc);
        readInto(a, mid + 1, hi, sc);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            int n = sc.nextInt();
            if (n < 0) {
                System.out.println("Error: array size cannot be negative");
                return;
            }
            if (n == 0) {
                System.out.println("Error: the array is empty, it has no maximum");
                return;
            }
            long[] a = new long[n];
            readInto(a, 0, n - 1, sc);
            long result = maxOf(a, 0, n - 1);
            System.out.println(result + " (calls: " + calls + ")");
        } catch (NoSuchElementException e) {            // also covers InputMismatchException
            System.out.println("Error: expected n and then exactly n integers");
        }
    }
}
