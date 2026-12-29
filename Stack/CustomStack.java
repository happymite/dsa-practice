
package Stack;

/*
    ==================== STACK ====================

    CONCEPT:
    Stack is a linear data structure that follows LIFO
    (Last In, First Out).

    The element inserted last is removed first.

    WHY DO WE NEED STACK?
    1. Function calls and recursion.
    2. Undo and redo operations.
    3. Expression evaluation.
    4. Parentheses matching.
    5. Backtracking problems.

    BASIC OPERATIONS:
    1. push() -> Insert an element.
    2. pop()  -> Remove the top element.
    3. peek() -> Return the top element without removing it.

    IMPLEMENTATION:
    Here, we are implementing Stack using an Array.

    We use a pointer 'ptr' to keep track of the top element.

    ptr = -1 means the stack is empty.
*/


public class CustomStack {

    // Array used to store stack elements.
    protected int[] data;

    // Default capacity of the stack.
    private static final int DEFAULT_SIZE = 10;

    // Points to the top element of the stack.
    // Initially -1 because the stack is empty.
    int ptr = -1;


    // Constructor with default capacity.
    public CustomStack() {
        this(DEFAULT_SIZE);
    }


    // Constructor with custom capacity.
    public CustomStack(int size) {
        this.data = new int[size];
    }


    /*
        ==================== PUSH ====================

        CONCEPT:
        Push inserts an element at the top of the stack.

        WORKING:
        1. Check whether the stack is full.
        2. If full, insertion is not possible.
        3. Increment ptr.
        4. Insert the element at data[ptr].

        DRY RUN:

        Initially:
        data = [0, 0, 0, 0, 0]
        ptr = -1

        push(10):
        ptr = 0
        data[0] = 10

        push(20):
        ptr = 1
        data[1] = 20

        Stack: [10, 20]
        Top = 20

        CRITICAL POINT:
        Increment ptr BEFORE inserting the element.

        TIME COMPLEXITY: O(1)
        SPACE COMPLEXITY: O(1) auxiliary space.
    */

    public boolean push(int item) {

        if (isFull()) {
            System.out.println("Stack is full");
            return false;
        }

        ptr++;
        data[ptr] = item;

        return true;
    }


    /*
        ==================== POP ====================

        CONCEPT:
        Pop removes and returns the top element.

        WORKING:
        1. Check whether the stack is empty.
        2. Store the top element in a variable.
        3. Decrement ptr.
        4. Return the removed element.

        DRY RUN:

        Stack = [10, 20, 30]
        ptr = 2

        pop():

        removed = data[2] = 30
        ptr = 1

        Remaining logical stack = [10, 20]
        Returned value = 30

        CRITICAL POINTS:
        1. Store the element before decrementing ptr.
        2. We do not need to physically delete the
           element from the array.
        3. Decrementing ptr is enough because elements
           beyond ptr are no longer part of the stack.
        4. Always check underflow before popping.

        TIME COMPLEXITY: O(1)
        SPACE COMPLEXITY: O(1)
    */

    public int pop() throws stackexception {

        if (isEmpty()) {
            throw new stackexception("Stack is empty");
        }

        int removed = data[ptr];

        ptr--;

        return removed;
    }


    /*
        ==================== PEEK ====================

        CONCEPT:
        Peek returns the top element without removing it.

        WORKING:
        1. Check whether the stack is empty.
        2. Return data[ptr].
        3. Do not modify ptr.

        DRY RUN:

        Stack = [10, 20, 30]
        ptr = 2

        peek() returns 30.

        Stack remains = [10, 20, 30]
        ptr remains = 2

        CRITICAL POINT:
        Difference between pop() and peek():

        pop()  -> Returns element + removes it.
        peek() -> Only returns element.

        TIME COMPLEXITY: O(1)
        SPACE COMPLEXITY: O(1)
    */

    public int peek() throws stackexception {

        if (isEmpty()) {
            throw new stackexception("Stack is empty");
        }

        return data[ptr];
    }


    /*
        ==================== isFull() ====================

        CONCEPT:
        Checks whether the stack has reached its capacity.

        Last valid array index = data.length - 1.

        If ptr reaches this index, the stack is full.

        Example:
        Array size = 5
        Last index = 4

        ptr = 4 means stack is full.

        TIME COMPLEXITY: O(1)
    */

    protected boolean isFull() {
        return ptr == data.length - 1;
    }


    /*
        ==================== isEmpty() ====================

        CONCEPT:
        Checks whether the stack contains any elements.

        ptr = -1 means no element is present.

        TIME COMPLEXITY: O(1)
    */

    protected boolean isEmpty() {
        return ptr == -1;
    }


    /*
        ==================== COMPLEXITY SUMMARY ====================

        Operation       Time Complexity

        push()              O(1)
        pop()               O(1)
        peek()              O(1)
        isFull()            O(1)
        isEmpty()           O(1)

        NOTE:
        The array has a fixed capacity.
        This implementation does not automatically grow.

        TOTAL ARRAY SPACE: O(N)
        where N is the stack capacity.
    */

}
