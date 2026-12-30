package queue;

/*
=========================================================
                    QUEUE - FUNDAMENTALS
=========================================================

2. HOW IS A QUEUE INTERNALLY IMPLEMENTED?

A queue is an abstract data type (ADT).

It defines how data should behave, not necessarily
how data must be stored internally.

Common implementations:

1. Array
2. Linked List
3. Circular Array
4. Dynamic Array

Our current implementation uses:

int[] data;
int end = 0;

Here:
- data[] stores the actual elements.
- end represents the next available insertion index.
- data[0] represents the front element.

Example:

data = [10, 20, 30, 0, 0]
end  = 3

Front = 10
Rear  = 30

Important:
The array can contain unused positions.
Only indexes from 0 to end - 1 contain queue elements.

4. QUEUE POINTERS

A queue generally maintains two important positions:

FRONT:
Points to the element that will be removed next.

REAR:
Represents the insertion end.

In our current implementation:

end = next available insertion index.

Therefore:
- Front element = data[0]
- Rear element = data[end - 1]

Note:
Our implementation uses only one variable (end).
A circular queue generally uses front and rear separately.


5. TIME COMPLEXITY OF OUR CURRENT QUEUE

insert():
O(1)

remove():
O(N)

Reason:
After removing the first element, every remaining
element is shifted one position to the left.

front():
O(1)

isEmpty():
O(1)

isFull():
O(1)

display():
O(N)


6. WHY IS ARRAY SHIFTING NOT GOOD?

Consider:

[10, 20, 30, 40, 50]

Remove 10.

We have to shift:

20 -> index 0
30 -> index 1
40 -> index 2
50 -> index 3

Result:

[20, 30, 40, 50]

Every removal requires shifting the remaining elements.

If N elements are present, removal takes O(N).

Repeated removals can therefore become expensive.

Solution:
CIRCULAR QUEUE.

Q3. What is Queue Overflow?

Trying to insert an element when the queue is full.

Q4. What is Queue Underflow?

Trying to remove an element when the queue is empty.

Q5. Why is Circular Queue preferred over Linear Queue
in array-based implementation?

It avoids shifting elements and reuses free positions.

Q6. What is the difference between peek() and poll()?

peek() returns the front element without removing it.

poll() returns the front element and removes it.

Q7. Can Queue be implemented using Linked List?

Yes.

Maintain references to front and rear.

Insertion at rear = O(1)
Removal from front = O(1)


Q10. What is the difference between Queue and Deque?

Queue generally inserts at the rear and removes
from the front.

Deque (Double Ended Queue) supports insertion
and deletion at both ends.

=========================================================
                    KEY TAKEAWAY
=========================================================

Queue = FIFO
Stack = LIFO

Linear Array Queue:
Insertion = O(1)
Removal   = O(N)

Circular Array Queue:
Insertion = O(1)
Removal   = O(1)

Linked List Queue:
Insertion = O(1)
Removal   = O(1)

Understand front, rear, modulo and full/empty
conditions before writing the implementation.
=========================================================
*/

public class customQueue {
    private int[] data;

    private static final int DEFAULT_SIZE = 10;

    int end = 0;

    public customQueue() {
       this(DEFAULT_SIZE);
    }

    public customQueue(int size) {
        this.data = new int[size];
    }

    public boolean isFull(){
        return end == data.length;
    }

    public boolean isEmpty(){
        return end == 0;
    }

    public boolean insert(int item){
        if (isFull()){
            return false;
        }
        data[end++] = item;
        return true;
    }

    public int remove() throws Exception {
        if (isEmpty()){
            throw new Exception("Queue is empty");
        }
        int removed = data[0];
        for (int i = 1; i < end; i++) {
            data[i - 1] = data[i];
        }
        end--;
        return removed;
    }

    public int front() throws Exception {
        if (isEmpty()){
            throw new Exception("Queue is empty");
        }
        return data[0];
    }

    public void display(){
        for (int i = 0; i < end; i++) {
            System.out.print(data[i] + " <- ");
        }
        System.out.println("END");
    }

    /*
        ptr = 4
        data.length - 1 = 4

        Queue is full.

        STEP 2:
        Create a new array.

        Old capacity = 5
        New capacity = 5 * 2 = 10

        STEP 3:
        Copy old elements into the new array.

        Old array = [10, 20, 30, 28, 40]

        New array = [10, 20, 30, 28, 40, 0, 0, 0, 0, 0]

        STEP 4:
        Assign the new array to data.

        STEP 5:
        Call super.insert(89).

        end becomes 5.

        Final queue:
        [10, 20, 30, 28, 40, 89]

        New capacity = 10.

        CRITICAL POINTS:

        1. Copy elements before replacing the old array.
        2. end does not need to be reset during resizing.
        3. super.insert(item) calls the parent class method.
        4. Resizing happens only when the queue is full.

        TIME COMPLEXITY:
        Normal insert = O(1)
        Resizing insert = O(N)


        removing an element = O(N)  thats not good for queue implementation we should use circular queue for that


        AMORTIZED TIME COMPLEXITY = O(1)

        SPACE COMPLEXITY:
        O(N) for the queue array.
    */

}