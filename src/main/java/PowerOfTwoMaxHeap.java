import java.util.NoSuchElementException;

public class PowerOfTwoMaxHeap {
    private static final int INITIAL_CAPACITY = 10;

    private int[] heap = new int[INITIAL_CAPACITY];
    private int size;
    private final long branchingFactor;

    public PowerOfTwoMaxHeap(int exponent) {
        if (exponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative.");
        }

        // A Java array cannot contain more than Integer.MAX_VALUE elements, so
        // larger branching factors are equivalent to 2^31 for this heap.
        this.branchingFactor = 1L << Math.min(exponent, 31);
    }

    public void insert(int value) {
        if (size == heap.length) {
            grow();
        }

        int currentIndex = size++;
        heap[currentIndex] = value;

        while (currentIndex > 0) {
            int parentIndex = (int) ((currentIndex - 1L) / branchingFactor);
            if (heap[parentIndex] >= heap[currentIndex]) {
                break;
            }

            swap(parentIndex, currentIndex);
            currentIndex = parentIndex;
        }
    }

    public int popMax() {
        if (size == 0) {
            throw new NoSuchElementException("Cannot remove from an empty heap.");
        }

        int maximum = heap[0];
        size--;
        if (size > 0) {
            heap[0] = heap[size];
            siftDown(0);
        }
        return maximum;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void siftDown(int parentIndex) {
        while (true) {
            long firstChild = (long) parentIndex * branchingFactor + 1;
            if (firstChild >= size) {
                return;
            }

            long endExclusive = Math.min((long) size, firstChild + branchingFactor);
            int largestChildIndex = (int) firstChild;
            for (int childIndex = largestChildIndex + 1;
                 childIndex < endExclusive;
                 childIndex++) {
                if (heap[childIndex] > heap[largestChildIndex]) {
                    largestChildIndex = childIndex;
                }
            }

            if (heap[parentIndex] >= heap[largestChildIndex]) {
                return;
            }

            swap(parentIndex, largestChildIndex);
            parentIndex = largestChildIndex;
        }
    }

    private void grow() {
        if (heap.length == Integer.MAX_VALUE) {
            throw new OutOfMemoryError("Heap cannot grow beyond the maximum array size.");
        }

        int newCapacity = heap.length > Integer.MAX_VALUE / 2
            ? Integer.MAX_VALUE
            : heap.length * 2;
        int[] newHeap = new int[newCapacity];
        System.arraycopy(heap, 0, newHeap, 0, size);
        heap = newHeap;
    }

    private void swap(int firstIndex, int secondIndex) {
        int temporary = heap[firstIndex];
        heap[firstIndex] = heap[secondIndex];
        heap[secondIndex] = temporary;
    }
}
