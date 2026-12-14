import java.math.BigInteger;
import java.util.Scanner;

/**
 * Task 6. Tower of Hanoi: move n disks from A to C using B, print every move.
 * Input: n      Output: the moves, then the number of moves (calls: k)
 */
public class Task6 {
    static long calls = 0;
    static long moves = 0;
    static final int PRINT_LIMIT = 20;              // 2^20 - 1 moves is already about a million lines

    static void hanoi(int n, char from, char to, char via, boolean print) {
        calls++;
        if (n == 0) return;                         // base case: nothing to move
        hanoi(n - 1, from, via, to, print);         // 1) n-1 disks away from the big one
        moves++;
        if (print) System.out.println("disk " + n + ": " + from + " -> " + to);
        hanoi(n - 1, via, to, from, print);         // 3) n-1 disks back on top of it
    }

    // number of moves from the rule T(n) = 2*T(n-1) + 1, used when n is too big to run
    static BigInteger countMoves(int n) {
        if (n == 0) return BigInteger.ZERO;
        return countMoves(n - 1).multiply(BigInteger.TWO).add(BigInteger.ONE);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            System.out.println("Error: n must be an integer");
            return;
        }
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Error: the number of disks cannot be negative");
            return;
        }
        if (n > PRINT_LIMIT) {
            System.out.println("n = " + n + " is too big to print the moves, number of moves by the formula: "
                    + countMoves(n));
            return;
        }
        hanoi(n, 'A', 'C', 'B', true);
        System.out.println(moves + " (calls: " + calls + ")");
    }
}
