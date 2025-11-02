# Java Stream Operations Demo

A simple Java program demonstrating various stream operations with line-by-line console output:

- Map: Transform numbers by multiplying
- Filter: Get even numbers from a range
- FlatMap: Generate nested sequences
- Reduce: Sum numbers in a range
- Merge: Interleave two sequences
- Zip: Combine pairs of elements
- Concat: Join sequences in order

## Running the Demo

Compile and run using Java 8 or later:

```bash
javac ReactiveOperator.java
java ReactiveOperator
```

## Sample Output

```
=== MAP ===
2
4
6
8
10

=== FILTER ===
2
4
6
8
10

=== FLATMAP ===
A1
A2
B1
B2
C1
C2

=== REDUCE ===
Sum = 15

=== MERGE ===
A
1
B
2
C
3

=== ZIP ===
A1
B2
C3

=== CONCAT ===
X
Y
Z
```