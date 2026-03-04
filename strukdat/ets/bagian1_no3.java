import java.io.*; // for I/O

class QueueX {
    private int maxSize;
    private int[] queArray;
    private int front;
    private int rear;
    private int nItems;

    public QueueX(int s) {        // constructor
        maxSize = s;
        queArray = new int[maxSize];
        front = 0;
        rear = -1;
        nItems = 0;
    }

    public void insert(int j) {   // put item at rear of queue
        if (rear == maxSize - 1)  // deal with wraparound
            rear = -1;
        queArray[++rear] = j;     // increment rear and insert
        nItems++;                 // one more item
    }

    public int remove() {         // take item from front of queue
        int temp = queArray[front++]; // get value and incr front
        if (front == maxSize)     // deal with wraparound
            front = 0;
        nItems--;                 // one less item
        return temp;
    }

    public int peekFront() {      // peek at front of queue
        return queArray[front];
    }

    public boolean isEmpty() {    // true if queue in empty
        return (nItems == 0);
    }

    public boolean isFull() {     // true if queue in full
        return (nItems == maxSize);
    }

    public int size() {           // number of items in queue
        return nItems;
    }
} // end class QueueX


class QueueApp {
    public static void main(String[] args) {
        QueueX theQueue = new QueueX(5); // queue berkapasitas 5 items

        theQueue.insert(10); // insert 4 items
        theQueue.insert(20);
        theQueue.insert(30);
        theQueue.insert(40);

        theQueue.remove(); // remove 3 items
        theQueue.remove();
        theQueue.remove();

        theQueue.insert(50); // insert 4 more items
        theQueue.insert(60);
        theQueue.insert(70);
        theQueue.insert(80);

        while (!theQueue.isEmpty()) { // remove and display
            int n = theQueue.remove();
            System.out.print(n);
            System.out.print(" ");
        }
        System.out.println("");
    }
} // end class QueueApp
