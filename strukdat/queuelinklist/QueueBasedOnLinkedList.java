/** Queue ADT (Abstract Data Type) */
interface Queue<E> {
    void clear();
    void enqueue(E it);
    E dequeue();
    E frontValue();
    int length();
}

// Node untuk Linked Queue
class Link<E> {
    private E element;
    private Link<E> next;

    Link(E it, Link<E> nextVal) {
        element = it;
        next = nextVal;
    }
    Link(E it) { this(it, null); }

    public E element() { return element; }
    public Link<E> next() { return next; }
    public void setNext(Link<E> nextVal) { next = nextVal; }
}

// Implementasi Queue berbasis Linked List
public class QueueBasedOnLinkedList<E> implements Queue<E> {
    private Link<E> front;
    private Link<E> rear;
    private int size;

    public QueueBasedOnLinkedList() { init(); }
    public QueueBasedOnLinkedList(int size) { init(); }

    private void init() {
        front = rear = new Link<E>(null); // sentinel
        size = 0;
    }

    @Override
    public void clear() { init(); }

    @Override
    public void enqueue(E it) {
        rear.setNext(new Link<E>(it, null));
        rear = rear.next();
        size++;
    }

    @Override
    public E dequeue() {
        assert size != 0 : "Queue is empty";
        E it = front.next().element();
        front.setNext(front.next().next());
        if (front.next() == null) rear = front;
        size--;
        return it;
    }

    @Override
    public E frontValue() {
        assert size != 0 : "Queue is empty";
        return front.next().element();
    }

    @Override
    public int length() { return size; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Link<E> temp = front.next();
        while (temp != null) {
            sb.append(temp.element());
            if (temp.next() != null) sb.append(", ");
            temp = temp.next();
        }
        sb.append("]");
        return sb.toString();
    }
}
