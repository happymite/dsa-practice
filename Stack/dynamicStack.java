
package Stack;

/*
    ==================== DYNAMIC STACK ====================

    CONCEPT:

    A Dynamic Stack is a stack whose capacity increases
    automatically when the existing array becomes full.

    PROBLEM WITH CUSTOM STACK:

    A normal array-based stack has fixed capacity.

    Once the array becomes full, we cannot insert
    additional elements.

    SOLUTION:

    We use inheritance and method overriding to extend
    the functionality of CustomStack.

    When the stack becomes full:
    1. Create a new array of double the current size.
    2. Copy all elements from the old array.
    3. Assign the new array to data.
    4. Perform the normal push operation.

    IMPORTANT:
    We do not need to update ptr because its value
    remains the same during resizing.
*/


public class dynamicStack extends CustomStack {


    /*
        ==================== CONSTRUCTORS ====================

        CONSTRUCTOR 1:

        Calls the default constructor of CustomStack.

        Default capacity = 10.
    */

    public dynamicStack() {
        super();
    }


    /*
        CONSTRUCTOR 2:

        Calls CustomStack(int size).

        Initial capacity depends on the size provided.
    */

    public dynamicStack(int size) {
        super(size);
    }


    /*
        ==================== PUSH OPERATION ====================

        CONCEPT:

        We override the push() method of CustomStack.

        WHY OVERRIDE?

        The original push() method cannot insert elements
        when the array is full.

        Our overridden method first checks whether the
        stack is full.

        If full, it increases the capacity before calling
        the original push() method.

        DRY RUN:

        Initial capacity = 5

        Elements inserted:
        10, 20, 30, 28, 40

        ptr = 4

        Now push(89):

        STEP 1:
        Check isFull().

        ptr = 4
        data.length - 1 = 4

        Stack is full.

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
        Call super.push(89).

        ptr becomes 5.

        Final stack:
        [10, 20, 30, 28, 40, 89]

        New capacity = 10.

        CRITICAL POINTS:

        1. Copy elements before replacing the old array.
        2. ptr does not need to be reset during resizing.
        3. super.push(item) calls the parent class method.
        4. Resizing happens only when the stack is full.

        TIME COMPLEXITY:
        Normal push = O(1)
        Resizing push = O(N)

        AMORTIZED TIME COMPLEXITY = O(1)

        SPACE COMPLEXITY:
        O(N) for the stack array.
    */

    @Override
    public boolean push(int item) {

        // Check whether the stack is full.
        if (this.isFull()) {

            // Create a new array with double capacity.
            int[] temp = new int[data.length * 2];

            // Copy elements from old array to new array.
            for (int i = 0; i < data.length; i++) {
                temp[i] = data[i];
            }

            // Replace old array with new array.
            data = temp;
        }

        // Perform normal push operation.
        return super.push(item);
    }

}
