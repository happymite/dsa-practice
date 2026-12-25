package linkedlist;
// Problem: Count the number of nodes in a linked list
// Platform: GeeksforGeeks
// Topic: Linked List
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
public class operationsgfg {
    public static int getCount(Node head) {
        // Initialize count to 0 because no nodes have been visited yet
        int count = 0;
        Node curr = head;
        while (curr != null) {
            count++;
            // Move curr to the next node
            curr = curr.next;
        }
        return count;
    }
    public static void main(String[] args) {
        // Creating a linked list: 10 -> 20 -> 30 -> 40 -> null
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        // Calling getCount() and displaying the result
        System.out.println(getCount(head));
    }
}

/*
 * Dry Run:
 *
 * Linked List: 10 -> 20 -> 30 -> 40 -> null
 *
 * Initially: count = 0, curr = 10
 * 1st iteration: count = 1, curr = 20
 * 2nd iteration: count = 2, curr = 30
 * 3rd iteration: count = 3, curr = 40
 * 4th iteration: count = 4, curr = null
 *
 * Loop terminates because curr == null.
 * Final Answer: 4
 *
 * Edge Case:
 * If head == null, the loop never executes and returns 0.
 *
 * Time Complexity: O(n) - Every node is visited once.
 * Space Complexity: O(1) - Only one pointer and one counter are used.
 *
 * Approach: Iterative Traversal
 */