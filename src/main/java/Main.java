
public class Main {

    public static void main(String[] args) {

        // A four-way heap: each parent can have up to four children.
        PowerOfTwoMaxHeap heap = new PowerOfTwoMaxHeap(2);

        heap.insert(50);
        heap.insert(30);
        heap.insert(40);
        heap.insert(10);
        heap.insert(20);
        heap.insert(60);

        System.out.println("Insertion test completed.");
    }
}
