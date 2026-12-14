# Algorithms and Data Structures - Assignment 1: Recursion

Student barcode: 262703  (x = 2703, v = 3)

All functions are recursive (no loops) and count their calls. Java 11+.

| File | Task |
|---|---|
| `src/Task1.java` | sum of digits of n in base b |
| `src/Task2.java` | maximum of an array |
| `src/Task3.java` | a^n mod m, slow and fast version |
| `src/Task4.java` | G(n) = G(n-1) + G(n-2), plus the faster `gPair` |
| `src/Task6.java` | Tower of Hanoi |
| `src/Task7.java` | variant 3: all subsets of an array |
| `src/Experiments.java` | measurements for Tasks 3, 4 and 6 (used in the report) |

Task 5 is done by hand (see the report).

Run, for example:

    javac -d out src/*.java
    echo "2703 10" | java -cp out Task1
