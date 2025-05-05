import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import gemMine.MyArrayList;

import static org.junit.jupiter.api.Assertions.*;

//ZOMBIES testing
public class MyArrayListTest {

    private MyArrayList<String> list;

    @BeforeEach
    void setUp() {
        list = new MyArrayList<>();
    }

    //Z ero: Test behavior with an empty list
    @Test
    void testIsEmptyInitially() {
        assertTrue(list.isEmpty(), "List should be empty initially");
    }

    //O ne: Add one element and test integrity
    @Test
    void testAddOneElement() {
        list.add("A");
        assertEquals("A", list.get(0));
        assertEquals(1, list.size());
    }

    //M any: Add multiple elements and test integrity
    @Test
    void testAddMultipleElements() {
        list.add("A");
        list.add("B");
        list.add("C");
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("C", list.get(2));
    }

    //B oundary: Throws index out of bounds when adding at invalid index
    @Test
    void testAddAtInvalidIndexThrowsException() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(1, "X"));
    }

    //I nterface: Remove by index behaves correctly
    @Test
    void testRemoveByIndex() {
        list.add("A");
        list.add("B");
        String removed = list.remove(0);
        assertEquals("A", removed);
        assertEquals("B", list.get(0));
        assertEquals(1, list.size());
    }

    //E rror: Throws correct exception on invalid index
    @Test
    void testGetThrowsIllegalStateExceptionInsteadOfIndexOutOfBounds() {
        Exception exception = assertThrows(IllegalStateException.class, () -> list.get(0));
        assertTrue(exception.getMessage().contains("index"));
    }

    //S tate change: Check list changes state after adding then removing
    @Test
    void testSetElement() {
        list.add("A");
        list.set(0, "B");
        assertEquals("B", list.get(0));
    }

    //isFull() always returns true (MyArrayList flaw)
    @Test
    void testIsFullAlwaysReturnsTrue() {
        assertTrue(list.isFull(), "isFull should always return true per implementation");
    }

    //toString() returns expected format
    @Test
    void testToString() {
        list.add("A");
        list.add("B");
        assertEquals("{A, B}", list.toString());
    }

    //Removing non-existent element throws exception
    @Test
    void testRemoveNonExistentElement() {
        list.add("A");
        assertThrows(IllegalStateException.class, () -> list.remove("Y"));
    }

    //Contains returns true for existing element
    @Test
    void testContainsElement() {
        list.add("A");
        assertTrue(list.contains("A"));
    }

    //indexOf returns -1 for element not found
    @Test
    void testIndexOfNonExistentElement() {
        list.add("A");
        assertEquals(-1, list.indexOf("Z"));
    }
}
