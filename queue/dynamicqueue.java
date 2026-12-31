package queue;

public class dynamicqueue extends circularqueue {
    public dynamicqueue() {
        super();
    }

    public dynamicqueue(int size) {
        super(size);
    }

    @Override
    public boolean insert(int item) {
        if (isFull()) {
            // Double the size of the array
            int[] newData = new int[data.length * 2];
            for (int i = 0; i < data.length; i++) {
                newData[i] = data[(front + i) % data.length];
            }
            data = newData;
            front = 0;
            end = data.length;
        }
        return super.insert(item);
    }
    



public static void main(String[] args) throws Exception {
        dynamicqueue queue = new dynamicqueue(5);

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);
        queue.insert(50);

        queue.display();

        System.out.println("Removed: " + queue.remove());
        System.out.println("Front: " + queue.peek());

        queue.display();

        queue.insert(60);
        queue.display();
    }
}