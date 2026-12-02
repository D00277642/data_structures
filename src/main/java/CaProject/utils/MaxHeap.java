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

    //Returns the index of the parent
    private int getParent(int index){
        return (index - 1) / 2;
    }

    //return te index of the left child
    private int getLeftChild(int index){
        return 2 * index + 1;
    }

    //Returns the index of the right child
    private int getRightChild(int index){
        return 2 * index + 2;
    }

    //swaps two values in the heap
    private void swap(int index1, int index2){
        int temp = heap[index1];
        heap[index1] = heap[index2];
        heap[index2] = temp;
    }

    //Adds a new value to the heap
    public void insert(int value){
        if(count == heap.length){
            throw new IllegalStateException("Heap is full");
        }

        heap[count] = value;
        count++;
        heapifyUp(count - 1);
    }

    //move a value up to maintain the max-heap property
    private void heapifyUp(int index){
        while(index > 0 && heap[index] > heap[getParent(index)]){
            int parent = getParent(index);
            swap(index, parent);
            index = parent;
        }
    }

    //removes and returns the largest value
    public int removeMax(){
        if(isEmpty()){
            throw new IllegalStateException("Heap is empty");
        }

        int max = heap[0];
        heap[0] = heap[count - 1];
        count--;
        heapifyDown(0);
        return max;
    }

    //Moves a value down to maintan the max-heap property
    private void heapifyDown(int index){
        while(getLeftChild(index) < count){
            int largest = getLeftChild(index);
            int right = getRightChild(index);

            if(right < count && heap[right] > heap[largest]){
                largest = right;
            }
            if(heap[index] >= heap[largest]){
                break;
            }
            swap(index, largest);
            index = largest;
        }
    }
}
