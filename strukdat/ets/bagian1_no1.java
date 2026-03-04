public class bagian1_no1 {
    public static void main(String[] args) {
        // Uji dengan Integer
        LinkedList<Integer> ints = new LinkedList<>();
        System.out.println("Awal (kosong): " + ints);

        // add pada list kosong
        ints.add(10);
        System.out.println("Setelah add(10) pada list kosong: " + ints);

        // add berantai
        ints.add(20);
        ints.add(30);
        System.out.println("Setelah add(20), add(30): " + ints);

        // Uji dengan String
        LinkedList<String> strs = new LinkedList<>();
        System.out.println("\nList String awal: " + strs);
        strs.add("A");
        strs.add("B");
        strs.add("C");
        System.out.println("Setelah add A, B, C: " + strs);
    }
}

// Class LinkedList dan ListNode
class ListNode<E> {
    private E data;
    private ListNode<E> next;

    ListNode(E data) {
        this.data = data;
        this.next = null;
    }

    E getData() { return data; }
    ListNode<E> getNext() { return next; }
    void setNext(ListNode<E> next) { this.next = next; }
}

class LinkedList<E> {
    private ListNode<E> front;

    public LinkedList() {
        front = null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    // Versi add() yang sudah diperbaiki
    public void add(E target) {
        if (isEmpty()) {
            front = new ListNode<>(target);
        } else {
            ListNode<E> last = front;
            while (last.getNext() != null) {
                last = last.getNext();
            }
            last.setNext(new ListNode<>(target));
        }
    }

    // Untuk menampilkan isi list
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        ListNode<E> cur = front;
        while (cur != null) {
            sb.append(cur.getData());
            if (cur.getNext() != null) sb.append(", ");
            cur = cur.getNext();
        }
        sb.append("]");
        return sb.toString();
    }
}
