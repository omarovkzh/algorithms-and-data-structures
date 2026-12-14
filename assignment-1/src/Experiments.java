import java.math.BigInteger;

/**
 * Measurements for the report (Tasks 3, 4 and 6). No loops: every row is its own call.
 * Run: java Experiments
 */
public class Experiments {

    static int log2(long n) {                       // floor(log2 n), recursive
        return n <= 1 ? 0 : 1 + log2(n / 2);
    }

    // ---------- Task 3 ----------
    static void task3Row(long n) {
        Task3.callsSlow = 0;
        Task3.callsFast = 0;
        long a = 3, m = 1000;
        long slow = Task3.powSlow(a, n, m);
        long fast = Task3.powFast(a, n, m);
        long predictedSlow = n + 1;                 // n, n-1, ..., 0
        long predictedFast = log2(n) + 2;           // n, n/2, ..., 1, 0
        System.out.printf("n=%-5d slow: predicted %-5d measured %-5d | fast: predicted %-3d measured %-3d | same result: %b (%d)%n",
                n, predictedSlow, Task3.callsSlow, predictedFast, Task3.callsFast, slow == fast, fast);
    }

    static void task3Overflow(long n) {
        Task3.callsSlow = 0;
        try {
            Task3.powSlow(3, n, 1000);
            System.out.println("n=" + n + " slow: finished, calls " + Task3.callsSlow);
        } catch (StackOverflowError e) {
            System.out.println("n=" + n + " slow: StackOverflowError, nested calls reached " + Task3.callsSlow);
        }
        Task3.callsFast = 0;
        long fast = Task3.powFast(3, n, 1000);
        System.out.println("n=" + n + " fast: " + fast + " (calls: " + Task3.callsFast + ")");
    }

    // ---------- Task 4 ----------
    static void task4Row(int n) {
        Task4.calls = 0;
        Task4.callsFast = 0;
        long value = Task4.g(0, 1, n);
        long fastValue = Task4.gPair(0, 1, n)[0];
        System.out.printf("n=%-3d G=%-6d calls: %-6d fast version calls: %-3d same: %b%n",
                n, value, Task4.calls, Task4.callsFast, value == fastValue);
    }

    // ---------- Task 6 ----------
    static void task6Row(int n) {
        Task6.calls = 0;
        Task6.moves = 0;
        Task6.hanoi(n, 'A', 'C', 'B', false);
        System.out.printf("n=%-2d moves: %-3d (2^n-1 = %-3d) calls: %-3d (2^(n+1)-1 = %d)%n",
                n, Task6.moves, (1L << n) - 1, Task6.calls, (1L << (n + 1)) - 1);
    }

    // how many times does each disk move in Hanoi(n)? counted by a run
    static long[] diskMoves;
    static void count(int n, char from, char to, char via) {
        if (n == 0) return;
        count(n - 1, from, via, to);
        diskMoves[n]++;
        count(n - 1, via, to, from);
    }

    public static void main(String[] args) {
        System.out.println("=== Task 3: 3^n mod 1000 ===");
        task3Row(10);
        task3Row(100);
        task3Row(1000);
        task3Overflow(1_000_000);

        System.out.println("\n=== Task 4: calls of G(n), p=0 q=1 ===");
        task4Row(5);
        task4Row(10);
        task4Row(15);
        task4Row(20);

        System.out.println("\n=== Task 6: Hanoi ===");
        task6Row(1);
        task6Row(2);
        task6Row(3);
        task6Row(4);
        task6Row(5);
        task6Row(6);
        diskMoves = new long[11];
        count(10, 'A', 'C', 'B');
        System.out.println("n=10: disk 1 moves " + diskMoves[1] + " times, disk 2: " + diskMoves[2]
                + ", disk 3: " + diskMoves[3] + ", disk 10: " + diskMoves[10]);
    }
}
