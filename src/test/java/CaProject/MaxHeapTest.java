package CaProject;
import CaProject.utils.MaxHeap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MaxHeapTest {
    @Test
    public void testEmptyHeap(){
        MaxHeap heap = new MaxHeap();

        assertEquals(0, heap.size());
        assertTrue(heap.isEmpty());
    }

    @Test
    public void testInsert(){
        MaxHeap heap = new MaxHeap();

        heap.insert(10);
        heap.insert(20);
        heap.insert(30);

        assertEquals(3, heap.size());
        assertFalse(heap.isEmpty());
    }

    @Test
    public void testPeek(){
        MaxHeap heap = new MaxHeap();

        heap.insert(10);
        heap.insert(30);
        heap.insert(20);
        assertEquals(30, heap.peek());
        assertEquals(3, heap.size());

    }

    @Test
    public void testRemoveMax(){
        MaxHeap heap = new MaxHeap();
        heap.insert(10);
        heap.insert(30);
        heap.insert(20);

        assertEquals(30, heap.removeMax());
        assertEquals(2, heap.size());
        assertEquals(20, heap.peek());
    }

    @Test
    public void testDuplicates(){
        MaxHeap heap = new MaxHeap();
        heap.insert(30);
        heap.insert(10);
        heap.insert(30);

        assertEquals(3, heap.size());
        assertEquals(30, heap.removeMax());
        assertEquals(30, heap.removeMax());
        assertEquals(10, heap.removeMax());
        assertTrue(heap.isEmpty());
    }

    @Test
    public void testNegativeValues(){
        MaxHeap heap = new MaxHeap();
        heap.insert(-10);

        heap.insert(-30);
        heap.insert(-5);
        assertEquals(-5, heap.removeMax());
        assertEquals(-10, heap.removeMax());
        assertEquals(-30, heap.removeMax());
        assertTrue(heap.isEmpty());
    }

    @Test
    public void testRemoveEmpty(){
        MaxHeap heap = new MaxHeap();
        assertThrows(IllegalStateException.class, () -> {
            heap.removeMax();
        });
    }

    @Test
    public void testPeekEmpty(){
        MaxHeap heap = new MaxHeap();

        assertThrows(IllegalStateException.class, () -> {
            heap.peek();
        });
    }

    @Test
    public void testFullHeap(){
        MaxHeap heap = new MaxHeap();

        for(int i = 0; i < 10; i++){
            heap.insert(i);
        }
        assertEquals(10, heap.size());
        assertThrows(IllegalStateException.class, () -> {
            heap.insert(11);
        });
    }
}