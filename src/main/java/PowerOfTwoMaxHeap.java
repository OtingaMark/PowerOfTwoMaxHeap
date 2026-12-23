
public class PowerOfTwoMaxHeap {

    // Stores the elements of our heap.
    private int[] heap;

    // Tracks how many elements are currently in the heap.
    private int size;

    // Number of children each parent can have.
    private long branchingFactor;

    // Constructor: determines the branching factor.
    public PowerOfTwoMaxHeap(int exponent) {

        if (exponent < 0 || exponent >= 63) {
            throw new IllegalArgumentException(
                "Exponent must be between 0 and 62."
            );
        }

        // Calculates 2 raised to the supplied exponent.
        this.branchingFactor = 1L << exponent;

        // Initial storage capacity.
        this.heap = new int[10];

        this.size = 0;
    }
}
