
package linkedlist;

public class removenodefromend {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {

        // Handle empty list
        if (head == null) {
            return null;
        }

        // Count total nodes in the linked list
        ListNode curr = head;
        int count = 1;

        while (curr.next != null) {
            count++;
            curr = curr.next;
        }

        // Convert position from end to position from beginning
        // Formula: position = length - n + 1
        int pos = count - n + 1;

        ListNode p = head;
        int index = 1;

        // If target is the first node, update head
        if (pos == 1) {
            return head.next;
        }

        // Reach the node just before the target node
        while (index < pos - 1) {
            p = p.next;
            index++;
        }

        // Skip the target node
        p.next = p.next.next;

        return head;
    }

    // Display linked list
    static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        // Creating linked list: 1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        printList(head); // Output: 1 -> 2 -> 3 -> 4 -> 5
        // Remove 2nd node from the end
        head = removeNthFromEnd(head, 2);

        printList(head); // Output: 1 -> 2 -> 3 -> 5
    }
}


/*
1 → 2 → 3 → 4 → 5, n = 2
Length = 5
Position = 5 - 2 + 1 = 4

p stops at node 3 (position 3).
p.next points to node 4.

p.next = p.next.next;

3.next = 5

Output: 1 → 2 → 3 → 5/*

Complexity:
- Time: O(n) — one traversal for length and one for deletion.
- Auxiliary space: O(1) — no extra data structure.
Key concepts:
- Length-based linked-list traversal.
- Converting position from end to position from start.
- Deleting a node through pointer manipulation.
- Handling head deletion separately.*/