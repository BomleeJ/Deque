import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import java.util.*;
import org.junit.Before;
import org.junit.Test;

public class ResizingDequeImplTest {

  private ResizingDequeImpl<Integer> emptyDeque = new ResizingDequeImpl<>();
  private ResizingDequeImpl<String> smallDeque = new ResizingDequeImpl<>();
  private ResizingDequeImpl<Integer> largeDeque = new ResizingDequeImpl<>();

  @Before
  public void setupTestDeques() {
    smallDeque.addLast("Ahmad");
    smallDeque.addLast("Janat");
    smallDeque.addLast("Rahmah");
    smallDeque.addLast("Omar");

    for (int i = 0; i < 50; i++) {
      largeDeque.addLast(i);
    }
  }

  @Test
  public void testEmptyInitial() {
    assertEquals("Initialized Deque is not Empty", 0, emptyDeque.size());
  }

  @Test
  public void testEmptyAfterAdd() {
    emptyDeque.addFirst(1);
    emptyDeque.addFirst(2);
    emptyDeque.addFirst(3);

    emptyDeque.pollFirst();
    emptyDeque.pollFirst();
    emptyDeque.pollFirst();

    assertEquals("After Poll the Deque ain't Empty", 0, emptyDeque.size());
  }

  @Test
  public void sizeTestInitial() {
    assertEquals("Small deque size incorrect", 4, smallDeque.size());
    assertEquals("Large deque size incorrect", 50, largeDeque.size());
  }

  @Test
  public void sizeTestAfterAdd() {
    emptyDeque.addFirst(1);
    emptyDeque.addLast(2);
    emptyDeque.addFirst(3);

    assertEquals("Size after add incorrect", 3, emptyDeque.size());

    emptyDeque.pollFirst();
    emptyDeque.pollLast();
    emptyDeque.pollFirst();

    assertEquals("Size after poll incorrect", 0, emptyDeque.size());
  }

  @Test
  public void testAddFirstAndPollFirst() {
    emptyDeque.addFirst(1);
    emptyDeque.addFirst(2);
    emptyDeque.addFirst(3);

    assertEquals("pollFirst should return last added", 3, (int) emptyDeque.pollFirst());
    assertEquals("pollFirst should return second added", 2, (int) emptyDeque.pollFirst());
    assertEquals("pollFirst should return first added", 1, (int) emptyDeque.pollFirst());
  }

  @Test
  public void testAddLastAndPollLast() {
    emptyDeque.addLast(1);
    emptyDeque.addLast(2);
    emptyDeque.addLast(3);

    assertEquals("pollLast should return last added", 3, (int) emptyDeque.pollLast());
    assertEquals("pollLast should return second added", 2, (int) emptyDeque.pollLast());
    assertEquals("pollLast should return first added", 1, (int) emptyDeque.pollLast());
  }

  @Test
  public void testAddFirstAndPollLast() {
    emptyDeque.addFirst(1);
    emptyDeque.addFirst(2);
    emptyDeque.addFirst(3);

    assertEquals("pollLast should return first added", 1, (int) emptyDeque.pollLast());
    assertEquals("pollLast should return second added", 2, (int) emptyDeque.pollLast());
    assertEquals("pollLast should return last added", 3, (int) emptyDeque.pollLast());
  }

  @Test
  public void testAddLastAndPollFirst() {
    emptyDeque.addLast(1);
    emptyDeque.addLast(2);
    emptyDeque.addLast(3);

    assertEquals("pollFirst should return first added", 1, (int) emptyDeque.pollFirst());
    assertEquals("pollFirst should return second added", 2, (int) emptyDeque.pollFirst());
    assertEquals("pollFirst should return last added", 3, (int) emptyDeque.pollFirst());
  }

  @Test
  public void testPeekFirst() {
    emptyDeque.addFirst(10);
    emptyDeque.addFirst(20);
    assertEquals("peekFirst should return front element", 20, (int) emptyDeque.peekFirst());
    assertEquals("peekFirst should not remove element", 20, (int) emptyDeque.peekFirst());
    assertEquals("Size should not change after peek", 2, emptyDeque.size());
  }

  @Test
  public void testPeekLast() {
    emptyDeque.addLast(10);
    emptyDeque.addLast(20);
    assertEquals("peekLast should return back element", 20, (int) emptyDeque.peekLast());
    assertEquals("peekLast should not remove element", 20, (int) emptyDeque.peekLast());
    assertEquals("Size should not change after peek", 2, emptyDeque.size());
  }

  @Test(expected = NoSuchElementException.class)
  public void testPeekFirstEmpty() {
    emptyDeque.peekFirst();
  }

  @Test(expected = NoSuchElementException.class)
  public void testPeekLastEmpty() {
    emptyDeque.peekLast();
  }

  @Test(expected = NoSuchElementException.class)
  public void testPollFirstEmpty() {
    emptyDeque.pollFirst();
  }

  @Test(expected = NoSuchElementException.class)
  public void testPollLastEmpty() {
    emptyDeque.pollLast();
  }

  @Test
  public void testNullElements() {
    emptyDeque.addFirst(null);
    emptyDeque.addLast(null);
    assertEquals("Should support null elements", 2, emptyDeque.size());
    assertTrue("Should contain null", emptyDeque.peekFirst() == null);
    assertTrue("Should contain null", emptyDeque.peekLast() == null);
    assertTrue("Should poll null", emptyDeque.pollFirst() == null);
    assertTrue("Should poll null", emptyDeque.pollLast() == null);
  }


  @Test
  public void testIterator() {
    emptyDeque.addLast(1);
    emptyDeque.addLast(2);
    emptyDeque.addLast(3);

    Iterator<Integer> it = emptyDeque.iterator();
    assertTrue("Iterator should have next", it.hasNext());
    assertEquals("First element should be 1", 1, (int) it.next());
    assertEquals("Second element should be 2", 2, (int) it.next());
    assertEquals("Third element should be 3", 3, (int) it.next());
    assertFalse("Iterator should not have more elements", it.hasNext());
  }



  @Test
    public void testResizingOnAdd() {
        for (int i = 0; i < 100; i++) {
            emptyDeque.addLast(i);
        }

        assertEquals("capacity should be 128", 128, ((Object[]) emptyDeque.getArray()).length);
        for (int i = 0; i < 100; i++) {
            if (i > 68) {
                int x = 4;
                x++;
            }
            assertEquals("Elements should be preserved after resize", i, (int) emptyDeque.pollFirst());
        }
    }




  @Test
  public void testSingleElement() {
    emptyDeque.addFirst(42);
    assertEquals("Size should be 1", 1, emptyDeque.size());
    assertEquals("peekFirst should return element", 42, (int) emptyDeque.peekFirst());
    assertEquals("peekLast should return element", 42, (int) emptyDeque.peekLast());
    assertEquals("pollFirst should return element", 42, (int) emptyDeque.pollFirst());
    assertEquals("Deque should be empty after poll", 0, emptyDeque.size());
  }

  @Test
  public void testSingleElementAddLast() {
    emptyDeque.addLast(42);
    assertEquals("Size should be 1", 1, emptyDeque.size());
    assertEquals("peekFirst should return element", 42, (int) emptyDeque.peekFirst());
    assertEquals("peekLast should return element", 42, (int) emptyDeque.peekLast());
    assertEquals("pollLast should return element", 42, (int) emptyDeque.pollLast());
    assertEquals("Deque should be empty after poll", 0, emptyDeque.size());
  }


  @Test
  public void testIsEmpty() {
    assertEquals("New deque should be empty", 0, emptyDeque.size());
    emptyDeque.addFirst(1);
    assertTrue("Deque with element should not be empty", emptyDeque.size() > 0);
    emptyDeque.pollFirst();
    assertEquals("Deque after poll should be empty", 0, emptyDeque.size());
  }
}

