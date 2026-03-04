import java.util.LinkedList;

public interface List<E> {
    
    //ini semua adalah ADT
    public void clear();
    public void insert (E item);
    public void append (E item);
    public E remove();
    public void moveToStart();
    public void moveToEnd();
    public void prev();
    public void next();
    public int length();
    public int currPos();
    public void moveToPos (int pos);
    public E getValue();
    
}

class LinkedList {

    private E element;
    private LinkedList<E> next;

    //constructor
    LinkedList(E it, LinkedList<E> nextval){
        element = it;
        next = nextval;
    }
    LinkedList(LinkedList<E> nextval){
        next = nextval;
    }

    LinkedList<E> next(){
        return next;
    }

    LinkedList<E> setNext (LinkedList<E> nextval){
        return next = nextval;
    }

    E element(){
        return element;
    }

    E setElement (E it){
        return element = it;
    }

}

class LList implements List<E> {

    private LinkedList<E> head;
    private LinkedList<E> tail;
    protected LinkedList<E> curr;
    int cnt;

    //constructor
    LList(int size){
        this();
    }
    
    LList(){
        curr = tail = head = new LinkedList<E> (null);
        cnt = 0;
    }

    public void clear() {
        head.setNext (null);
        curr = tail = head = new LinkedList<E> (null);
        cnt = 0;
    }

    public void moveToStart(){
        curr = head;
    }

    public void moveToEnd(){
        curr = tail;
    }

    public int length(){
        return cnt;
    }

    public void next(){
        if(curr != tail){
            curr = curr.next;
        }
    }

    public E getValue(){
        assert curr.next() != null : "Nothing to get";
        return curr.next().element();
    }

    public void insert(E it){
        curr.setNext(new LinkedList<E>(it, curr.next()));
        if(tail == curr){
            tail = curr.next();
        }
        cnt++;
    }

    public void append(E it){
        tail = tail.setNext(new LinkedList<E>(it, null));
        cnt++;
    }

    public E remove(){
        if(curr.next() == null){
            return null;
        }
        E it = curr.next().element();
        if(tail == curr.next){
            tail = curr;
        }
        curr.setNext(curr.next().next());
        cnt--;
        return it;
    }

    public void prev(){
        if(curr == head){
            return;
        }
        LinkedList<E> temp = head;
        while (temp.next() != curr) {
            temp = temp.next();
        }
        curr = temp;
    }

    public int currPos(){
        LinkedList<E> temp = head;
        int i;
        for (i = 0; curr != temp; i++) {
            temp = temp.next();
        }
        return i;
    }

    public void moveToPos(int pos){
        assert (pos >= 0) && (pos <= cnt) : "Position out of range";
        curr = head;
        for (int i = 0; i < pos; i++) {
            curr = curr.next();
        }
    }

    
}