public class Main {
    public static void main(String[] args) {

        CustomLinkedList list = new CustomLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);
        list.addFirst(5);

        list.display();   // 5 -> 10 -> 20 -> 30 -> null

        list.delete(20);
        list.display();   // 5 -> 10 -> 30 -> null

        System.out.println(list.contains(10)); // true
        System.out.println(list.contains(50)); // false
    }
}