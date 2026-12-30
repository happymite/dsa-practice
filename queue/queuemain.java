package queue;

public class queuemain {
    public static void main(String[] args) throws Exception {
        customQueue queue = new customQueue(5);

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);
        queue.insert(50);

        queue.display();

        System.out.println("Removed: " + queue.remove());
        System.out.println("Front: " + queue.front());

        queue.display();

        queue.insert(60);
        queue.display();
    }
}
