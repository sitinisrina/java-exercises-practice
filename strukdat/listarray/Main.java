public class Main {
    public static void main(String[] args) {
        ListBasedOnArray<Integer> list = new ListBasedOnArray<>(5);

        list.append(10);
        list.append(20);
        list.append(30);
        System.out.println(list);

        list.moveToPos(1);
        list.insert(15);
        System.out.println(list);

        list.remove();
        System.out.println(list);
    }
}
