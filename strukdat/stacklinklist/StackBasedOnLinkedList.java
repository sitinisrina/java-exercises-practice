/** =======================
 *  Stack ADT (Interface)
 *  ======================= */
interface Stack<E> {
    void clear();
    void push(E it);
    E pop();
    E topValue();
    int length();
}

/** =======================
 *  Node (Link) untuk Linked Stack
 *  ======================= */
class Link<E> {
    private E element;
    private Link<E> next;

    Link(E it, Link<E> nextVal) {
        element = it;
        next = nextVal;
    }
    Link(E it) { this(it, null); }

    E element() { return element; }
    Link<E> next() { return next; }
    void setNext(Link<E> nextVal) { next = nextVal; }
}

/** =======================
 *  Implementasi Stack berbasis Linked List
 *  ======================= */
public class StackBasedOnLinkedList<E> implements Stack<E> {
    private Link<E> top; // pointer ke node paling atas
    private int size;    // jumlah elemen

    public StackBasedOnLinkedList() { top = null; size = 0; }
    public StackBasedOnLinkedList(int ignored) { top = null; size = 0; }

    @Override
    public void clear() {
        top = null;
        size = 0;
    }

    @Override
    public void push(E it) {
        top = new Link<E>(it, top);
        size++;
    }

    @Override
    public E pop() {
        assert top != null : "Stack is empty";
        E it = top.element();
        top = top.next();
        size--;
        return it;
    }

    @Override
    public E topValue() {
        assert top != null : "Stack is empty";
        return top.element();
    }

    @Override
    public int length() { return size; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[top -> ");
        Link<E> cur = top;
        while (cur != null) {
            sb.append(cur.element());
            cur = cur.next();
            if (cur != null) sb.append(", ");
        }
        sb.append("] (size=").append(size).append(")");
        return sb.toString();
    }
}
