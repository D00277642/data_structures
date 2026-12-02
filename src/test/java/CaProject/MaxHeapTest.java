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
}