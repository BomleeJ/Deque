import java.util.Iterator;
import java.util.NoSuchElementException;

public class ResizingDequeImpl<E> implements ResizingDeque<E> {
    int capacity = 2;
    E[] deque = (E[]) new Object[capacity];
    int head = 0;
    int tail = 0;
    int size = 0;

    @Override
    public int size() {
        return size;
    }

    private int getNextHead() {
        if (head - 1 >= 0) {
            return head - 1;
        }
        return capacity - 1;
    }

    private int getNextTail() {
        return (tail + 1) % capacity;
    }

    private int getFormerTail() {
        if (tail == 0) {
            return capacity - 1;
        }
        return tail - 1;
    }

    private int getFormerHead() {
        if (head == capacity - 1) {
            return 0;
        }
        return head + 1;
    }

    @Override
    public E[] getArray() {
        return deque;
    }


    private void doubleArrayCapacity() {
        int newCap = capacity * 2;
        resizeArray(newCap);
    }

    private void resizeArray(int newCap) {
        E[] newDeque = (E[]) new Object[newCap];
        Iterator<E> it = iterator();
        int idx = 0;
        while (it.hasNext()) {
            newDeque[idx] = it.next();
            idx++;
        }
        deque = newDeque;
        capacity = newCap;

        head = 0;
        tail = size - 1;
    }

    private void halfArrayCapacity() {
        int newCap = Math.max(capacity / 2, 2);
        resizeArray(newCap);

    }



    @Override
    public void addFirst(E e) {
        if (size == 0) {
            deque[0] = e;
            size++;
            return;
        }

        if (size == capacity)
        {
            doubleArrayCapacity();
        }

        head = getNextHead();
        deque[head] = e;
        size++;

    }

    @Override
    public void addLast(E e) {
        if (size == 0) {
            deque[0] = e;
            size++;
            return;
        }

        if (size == capacity)
        {
            doubleArrayCapacity();
        }

        tail = getNextTail();
        deque[tail] = e;
        size++;
    }
    public void emptyCheck(String msg) {
        if (size == 0)
            throw new NoSuchElementException("Deck is empty! in " + msg);
    }

    @Override
    public E pollFirst() {
        emptyCheck("pollFirst");
        E val = deque[head];
        deque[head] = null;
        head = getFormerHead();
        size--;
        if (size < capacity / 4) {
            halfArrayCapacity();
        }
        return val;
    }

    @Override
    public E pollLast() {
        emptyCheck("pollLast");
        E val = deque[tail];
        deque[tail] = null;
        tail = getFormerTail();
        size--;
        if (size < capacity / 4) {
            halfArrayCapacity();
        }
        return val;
    }

    @Override
    public E peekFirst() {
        emptyCheck("peekFirst");
        return deque[head];
    }

    @Override
    public E peekLast() {
        emptyCheck("peekLast");
        return deque[tail];
    }

    @Override
    public Iterator<E> iterator() {
        return new DequeIterator();
    }

    private class DequeIterator implements Iterator<E> {
        private int currentIdx = head;
        private int count;

        @Override
        public boolean hasNext() {
            return count < size;
        }

        @Override
        public E next() {
            E val = deque[currentIdx];
            currentIdx = (currentIdx + 1) % capacity;
            count++;
            return val;
        }


    }
}
