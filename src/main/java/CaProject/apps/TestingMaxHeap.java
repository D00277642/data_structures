package CaProject.apps;
import CaProject.utils.MaxHeap;

public class TestingMaxHeap {
    public static void main(String[] args) {

        MaxHeap heap = new MaxHeap();

        System.out.println("Heap size: " + heap.size());
        System.out.println("Is heap empty: " + heap.isEmpty());

    }
}