import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.PriorityQueue;
import java.util.Random;

public class PowerOfTwoMaxHeapTest {
    public static void main(String[] args) {
        testEmptyHeap();
        testNegativeExponent();

        int[] exponents = {0, 1, 2, 5, 30, 31, 62, Integer.MAX_VALUE};
        for (int exponent : exponents) {
            testEdgeValues(exponent);
            testAgainstReference(exponent, 180, exponent + 17L);
        }

        testRepeatedResizing();
        testRandomizedOperations();
        System.out.println("All PowerOfTwoMaxHeap tests passed.");
    }

    private static void testEmptyHeap() {
        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(1);
        assertState(heap, 0, true);
        expectThrows(NoSuchElementException.class, heap::popMax);

        heap.insert(-17);
        assertState(heap, 1, false);
        assertEquals(-17, heap.popMax(), "single-element maximum");
        assertState(heap, 0, true);
        expectThrows(NoSuchElementException.class, heap::popMax);
    }

    private static void testNegativeExponent() {
        expectThrows(IllegalArgumentException.class, () -> new PowerOfTwoMaxHeap(-1));
    }

    private static void testEdgeValues(int exponent) {
        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(exponent);
        int[] values = {
            0, -1, 1, Integer.MIN_VALUE, Integer.MAX_VALUE,
            -1, 0, Integer.MAX_VALUE, -42, 42
        };
        for (int value : values) {
            heap.insert(value);
        }

        assertState(heap, values.length, false);
        int previous = Integer.MAX_VALUE;
        while (!heap.isEmpty()) {
            int maximum = heap.popMax();
            if (maximum > previous) {
                throw new AssertionError("Values were not removed in descending order.");
            }
            previous = maximum;
        }
        assertState(heap, 0, true);
    }

    private static void testAgainstReference(int exponent, int count, long seed) {
        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(exponent);
        PriorityQueue<Integer> reference = new PriorityQueue<>(Comparator.reverseOrder());
        Random random = new Random(seed);

        for (int index = 0; index < count; index++) {
            int value = random.nextInt(101) - 50;
            heap.insert(value);
            reference.add(value);
            assertMatchesReference(heap, reference);
        }

        while (!reference.isEmpty()) {
            assertEquals(reference.remove(), heap.popMax(), "reference maximum");
            assertMatchesReference(heap, reference);
        }
    }

    private static void testRepeatedResizing() {
        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(2);
        PriorityQueue<Integer> reference = new PriorityQueue<>(Comparator.reverseOrder());

        for (int value = -2048; value < 2048; value++) {
            heap.insert(value);
            reference.add(value);
        }
        assertMatchesReference(heap, reference);

        while (!reference.isEmpty()) {
            assertEquals(reference.remove(), heap.popMax(), "resizing maximum");
        }
        assertState(heap, 0, true);
    }

    private static void testRandomizedOperations() {
        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(2);
        PriorityQueue<Integer> reference = new PriorityQueue<>(Comparator.reverseOrder());
        Random random = new Random(20261223L);

        for (int operation = 0; operation < 3000; operation++) {
            if (reference.isEmpty() || random.nextInt(3) != 0) {
                int value = random.nextInt();
                heap.insert(value);
                reference.add(value);
            } else {
                assertEquals(reference.remove(), heap.popMax(), "randomized maximum");
            }
            assertMatchesReference(heap, reference);
        }

        while (!reference.isEmpty()) {
            assertEquals(reference.remove(), heap.popMax(), "final randomized maximum");
        }
        assertState(heap, 0, true);
    }

    private static void assertMatchesReference(
        PowerOfTwoMaxHeap heap,
        PriorityQueue<Integer> reference
    ) {
        assertState(heap, reference.size(), reference.isEmpty());
        if (!reference.isEmpty()) {
            int expectedMaximum = reference.remove();
            if (heap.popMax() != expectedMaximum) {
                throw new AssertionError("Heap maximum did not match the reference queue.");
            }
            heap.insert(expectedMaximum);
            reference.add(expectedMaximum);
        }
    }

    private static void assertState(PowerOfTwoMaxHeap heap, int expectedSize, boolean expectedEmpty) {
        assertEquals(expectedSize, heap.size(), "heap size");
        if (heap.isEmpty() != expectedEmpty) {
            throw new AssertionError("Unexpected empty-state result.");
        }
    }

    private static void assertEquals(int expected, int actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }

    private static void expectThrows(Class<? extends Throwable> expectedType, Runnable action) {
        try {
            action.run();
        } catch (RuntimeException exception) {
            if (expectedType.isInstance(exception)) {
                return;
            }
            throw new AssertionError(
                "Expected " + expectedType.getSimpleName() + " but got " + exception,
                exception
            );
        }
        throw new AssertionError("Expected " + expectedType.getSimpleName() + " to be thrown.");
    }
}
