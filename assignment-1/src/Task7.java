import java.util.Scanner;

/** Task 7, variant 3 (v = 3): all subsets of an array. Input: the elements on one line */
public class Task7 {
    static long calls = 0;
    static long count = 0;
    static final StringBuilder out = new StringBuilder();
    static final int MAX_SIZE = 20;

    // chosen: the elements taken so far, written like "1,3"
    static void subsets(String[] items, int index, String chosen) {
        calls++;
        if (index == items.length) {                // base case: every element has been decided
            count++;
            out.append('{').append(chosen).append("} ");
            return;
        }
        subsets(items, index + 1, chosen);          // without items[index]
        subsets(items, index + 1, chosen.isEmpty() ? items[index] : chosen + "," + items[index]); // with it
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.hasNextLine() ? sc.nextLine().trim() : "";
        String[] items = line.isEmpty() ? new String[0] : line.split("\\s+");
        if (items.length > MAX_SIZE) {
            System.out.println("Error: too many elements, there would be 2^size subsets (limit " + MAX_SIZE + ")");
            return;
        }
        subsets(items, 0, "");
        System.out.println(count + " subsets: " + out.toString().trim());
        System.out.println("(calls: " + calls + ")");
    }
}
