package linkedlist;

public class main {
    public static void main(String[] args) {
        ll list = new ll();
        list.insertfirst(10);
        list.insertfirst(20);
        list.insertfirst(30);
        list.insertfirst(40);
        list.insertfirst(50);
        list.insertlast(60);
        list.insert(70, 3);
        list.insert(100, 5);

        list.display();
    }
}
