# Power-of-Two Max Heap

An array-backed max heap with a configurable branching factor of `2^exponent`.
The exponent must be non-negative. Values may be duplicated and may be any
Java `int`. Calling `popMax()` on an empty heap throws
`NoSuchElementException`.

## Compile and run

From the repository root, with a JDK installed:

```text
mkdir out
javac -d out src/main/java/PowerOfTwoMaxHeap.java src/main/java/Main.java
java -cp out Main
```

## Run tests

The test runner has no external dependencies. It checks edge cases and compares
the heap with a reverse-order `PriorityQueue`:

```text
mkdir out
javac -d out src/main/java/PowerOfTwoMaxHeap.java src/main/java/Main.java src/test/java/PowerOfTwoMaxHeapTest.java
java -cp out PowerOfTwoMaxHeapTest
```
