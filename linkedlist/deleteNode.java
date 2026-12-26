
package linkedlist;

// Problem: Delete a Node at a Given Position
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
public class deleteNode {
    public static void deletenode(Node head, int x) {
        // temp points to the first node initially
        Node temp = head;
        // Position starts from 1 (1-based indexing)
        int index = 1;
        // Special Case: If the first node needs to be deleted
        if (x == 1) {
            head = temp.next;
        }
        Node prev = null;
        // Traverse until temp reaches the required position
        // index < x ensures we stop at the target node
        while (temp.next != null && index < x) {
            prev = temp;
            temp = temp.next;
            index++;
        }
        // Skip the target node by connecting prev to temp.next
        // This removes temp from the linked list
        prev.next = temp.next;
    }

    public static void main(String[] args) {

        // Creating linked list: 10 -> 20 -> 30 -> 40 -> null
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        head.next.next.next = new Node(40);
        System.out.println("Initial Linked List: 10 -> 20 -> 30 -> 40 -> null");
        deletenode(head, 3);
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }

        System.out.println("null");
    }
}

/*
 * DRY RUN:
 *
 * Initial Linked List:
 * 10 -> 20 -> 30 -> 40 -> null
 *
 * x = 3
 *
 * Initially:
 * temp = 10
 * prev = null
 * index = 1
 *
 * First iteration:
 * prev = 10
 * temp = 20
 * index = 2
 *
 * Second iteration:
 * prev = 20
 * temp = 30
 * index = 3
 *
 * Loop terminates because index == x.
 *
 * Deletion:
 * prev.next = temp.next
 *
 * Before:
 * 20 -> 30 -> 40
 *
 * After:
 * 20 -> 40
 *
 * Final Linked List:
 * 10 -> 20 -> 40 -> null
 *
 * IMPORTANT CONCEPTS:
 *
 * 1. 1-based indexing:
 *    The first node is at position 1, not 0.
 *
 * 2. temp:
 *    Points to the node that needs to be deleted.
 *
 * 3. prev:
 *    Points to the node immediately before temp.
 *
 * 4. Node deletion:
 *    We change references instead of shifting node data.
 *
 * 5. Head handling:
 *    Deleting the first node requires updating head separately.
 *
 * EDGE CASES:
 * - Deleting the first node.
 * - Deleting the last node.
 * - Deleting a middle node.
 * - Single-node linked list.
 *
 * Assumption: x is a valid position as per GFG constraints.
 *
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1) auxiliary space.
 *
 * APPROACH: Iterative Traversal using Two Pointers.
 */
