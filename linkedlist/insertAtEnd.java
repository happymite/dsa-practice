package linkedlist;
// Problem: Insert a Node at the End of a Linked List
// Platform: GeeksforGeeks
// Topic: Linked List
class Node {
    int data;
    Node next;

    Node(int x) {
        data = x;
        next = null;
    }
}
public class insertAtEnd {

    public static Node insertAtEnd(Node head, int x) {
        // Create a new node with the given value
        // Its next pointer is initially null
        Node newNode = new Node(x);
        if (head == null) {
            return newNode;
        }
        // Start traversing from the head
        // We use a temporary pointer so that head is not lost
        Node last = head;
        // Traverse until the last node is reached
        // The last node is identified by last.next == null
        while (last.next != null) {
            last = last.next;
        }
        // Connect the current last node to the new node
        last.next = newNode;
        return head;
    }
    public static void main(String[] args) {

        // Creating a linked list: 10 -> 20 -> 30 -> null
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        System.out.println("Initial Linked List: 10 -> 20 -> 30 -> null");
        // Insert 40 at the end
        head = insertAtEnd(head, 40);

        // Display the updated linked list
        Node curr = head;

        while (curr != null) {
            System.out.print("updated linked list"+curr.data + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }
}

/*
 * Dry Run:
 *
 * Initial Linked List: 10 -> 20 -> 30 -> null
 * x = 40
 *
 * Step 1: Create newNode containing 40.
 *         newNode.next = null
 *
 * Step 2: head is not null.
 *
 * Step 3: Start last from head (10).
 *
 * Step 4: Traverse:
 *         last = 10 -> 20 -> 30
 *
 * Step 5: last.next is null, so 30 is the last node.
 *
 * Step 6: last.next = newNode
 *
 * Final Linked List:
 * 10 -> 20 -> 30 -> 40 -> null
 *
 * Important Concepts:
 * 1. head stores the address/reference of the first node.
 * 2. last is a temporary pointer used for traversal.
 * 3. last.next == null identifies the last node.
 * 4. We return head because insertion at the end does not
 *    change the starting node of a non-empty linked list.
 *
 * Edge Cases:
 * - Empty list: New node becomes the head.
 * - Single-node list: New node is attached after the first node.
 *
 * Time Complexity: O(n) - Traversal may visit every node.
 * Space Complexity: O(1) - Only one new node and a temporary pointer.
 */