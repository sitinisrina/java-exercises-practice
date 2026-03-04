// Interface List (ADT versi custom, bukan java.util.List)
interface List<E> {
    void clear();
    void moveToStart();
    void moveToEnd();
    void prev();
    void next();
    int length();
    int currPos();
    void moveToPos(int pos);
    E getValue();
    void insert(E num);
    void append(E num);
    E remove();
}

// Implementasi Array-based List
public class ListBasedOnArray<E> implements List<E> {
    private static final int DEFAULT_SIZE = 10;

    private final int maxSize;   // kapasitas maksimum (fixed)
    private int listSize;        // banyak elemen terisi
    private int curr;            // posisi kursor: 0..listSize
    private final E[] listArray; // penyimpanan elemen

    // Konstruktor default
    public ListBasedOnArray() {
        this(DEFAULT_SIZE);
    }

    // Konstruktor dengan ukuran awal
    @SuppressWarnings("unchecked")
    public ListBasedOnArray(int size) {
        this.maxSize = size;
        this.listSize = 0;
        this.curr = 0;
        this.listArray = (E[]) new Object[size];
    }

    // Mengosongkan list (array tetap dipakai)
    @Override
    public void clear() {
        listSize = 0;
        curr = 0;
    }

    // Pindah kursor ke awal
    @Override
    public void moveToStart() {
        curr = 0;
    }

    // Pindah kursor ke akhir (after last)
    @Override
    public void moveToEnd() {
        curr = listSize;
    }

    // Geser kursor satu langkah ke kiri
    @Override
    public void prev() {
        if (curr != 0) curr--;
    }

    // Geser kursor satu langkah ke kanan
    @Override
    public void next() {
        if (curr < listSize) curr++;
    }

    // Panjang list (banyak elemen)
    @Override
    public int length() {
        return listSize;
    }

    // Posisi kursor saat ini
    @Override
    public int currPos() {
        return curr;
    }

    // Pindah kursor ke posisi tertentu
    @Override
    public void moveToPos(int pos) {
        assert (pos >= 0) && (pos <= listSize) : "Position out of range";
        curr = pos;
    }

    // Nilai pada posisi kursor
    @Override
    public E getValue() {
        assert (curr >= 0) && (curr < listSize) : "No current element";
        return listArray[curr];
    }

    // Sisipkan "num" di posisi kursor (geser ke kanan elemen setelahnya)
    @Override
    public void insert(E num) {
        assert listSize < maxSize : "List capacity exceeded";
        for (int i = listSize; i > curr; i--) {
            listArray[i] = listArray[i - 1];
        }
        listArray[curr] = num;
        listSize++;
    }

    // Tambahkan "num" di akhir
    @Override
    public void append(E num) {
        assert listSize < maxSize : "List capacity exceeded";
        listArray[listSize++] = num;
    }

    // Hapus & kembalikan elemen pada posisi kursor (geser ke kiri elemen setelahnya)
    @Override
    public E remove() {
        assert (curr >= 0) && (curr < listSize) : "No current element";
        E num = listArray[curr];
        for (int i = curr; i < listSize - 1; i++) {
            listArray[i] = listArray[i + 1];
        }
        listSize--;
        return num;
    }

    // Tambahan opsional: memudahkan debug/print isi list
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        for (int i = 0; i < listSize; i++) {
            if (i > 0) sb.append(", ");
            sb.append(listArray[i]);
        }
        sb.append("] (curr=").append(curr).append(')');
        return sb.toString();
    }
}
