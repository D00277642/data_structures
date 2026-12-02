package CaProject.utils;

public class MaxHeap {
    //Sets the starting capacity of the heap to 10.
    private final static int INITIAL_SIZE = 10;
    //Creates an array to store the values
    private int[] heap = new int[INITIAL_SIZE];

    //Keeps track of how many values are stored.
    private int count = 0;

    //Returns the number of stored values
    public int size(){
        return count;
    }

    //Check if the heap s empty
    public boolean isEmpty(){
        return count == 0;
    }

    //Returns the largest value without removing it
    public int peek(){
        if(isEmpty()){
            throw new IllegalStateException("Heap is empty");
        }

        return heap[0];
    }
}
