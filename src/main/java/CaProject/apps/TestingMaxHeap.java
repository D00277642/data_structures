package CaProject.apps;
import CaProject.utils.MaxHeap;

public class TestingMaxHeap {
    public static void main(String[] args) {

        MaxHeap heap = new MaxHeap();

        heap.insert(90);
        heap.insert(70);
        heap.insert(50);
        heap.insert(100);

        System.out.println("Heap size: " + heap.size());
        System.out.println("Is heap empty: " + heap.isEmpty());
        System.out.println("Largest value: " + heap.peek());
        System.out.println("Removed value: " + heap.removeMax());
        System.out.println("Heap size after removal: " + heap.size());
        System.out.println("New largest value: " + heap.peek());
    }
}