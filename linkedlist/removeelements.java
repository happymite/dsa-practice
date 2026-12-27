
package linkedlist;
public class removeelements {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static ListNode removeElements(ListNode head, int val) {

        // STEP 1: Remove all matching nodes from the beginning
        // Keep updating head until the first non-matching node is found
        while (head != null && head.val == val) {
            head = head.next;
        }
        // If every node was deleted, return null
        if (head == null) {
            return null;
        }
        // STEP 2: Initialize two pointers
        // prev = last node retained in the linked list
        // temp = current node being checked
        ListNode prev = head;
        ListNode temp = head.next;
        while (temp != null) {
            // CASE 1: Current node needs to be deleted
            if (temp.val == val) {
                // Bypass the current node
                prev.next = temp.next;
            }
                // Do not move prev because the current node was deleted
            
            // CASE 2: Current node needs to be retained
            else {
                prev = temp;
            }
            temp = temp.next;
        }
        return head;
    }

    // Print linked list
    static void printList(ListNode head) {
        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        // Creating linked list: 1 -> 6 -> 2 -> 6 -> 3 -> 6
        ListNode head = new ListNode(1);
        head.next = new ListNode(6);
        head.next.next = new ListNode(2);
        head.next.next.next = new ListNode(6);
        head.next.next.next.next = new ListNode(3);
        head.next.next.next.next.next = new ListNode(6);

        int val = 6;

        System.out.println("Original Linked List:");
        printList(head);

        head = removeElements(head, val);

        System.out.println("After Removing " + val + ":");
        printList(head);

        // Expected Output:
        // 1 -> 6 -> 2 -> 6 -> 3 -> 6 -> null
        // 1 -> 2 -> 3 -> null
    }
}

/*
DRY RUN:

Input:
1 -> 6 -> 2 -> 6 -> 3 -> 6
val = 6

| temp | Action | prev |
|------|--------|------|
| 6    | Delete | 1    |
| 2    | Keep   | 2    |
| 6    | Delete | 2    |
| 3    | Keep   | 3    |
| 6    | Delete | 3    |

Output:
1 -> 2 -> 3 -> null


IMPORTANT CONCEPTS:

1. head:
   Points to the beginning of the linked list.
   Update it separately when initial nodes need deletion.

2. temp:
   Traverses every remaining node.

3. prev:
   Tracks the last node that has been retained.

4. When deleting:
   prev.next = temp.next;
   Do not move prev.

5. When retaining:
   Move prev = temp.

6. Always move temp forward.


EDGE CASES:

1. Empty list:
   null -> null

2. All nodes match:
   6 -> 6 -> 6 -> null
   Output: null

3. No nodes match:
   1 -> 2 -> 3 -> null
   Output: 1 -> 2 -> 3 -> null

4. Consecutive matching nodes:
   1 -> 6 -> 6 -> 6 -> 2
   Output: 1 -> 2

5. Only one matching node:
   6 -> null
   Output: null


COMPLEXITY ANALYSIS:

Time Complexity: O(n)
- Each node is visited at most once.

Auxiliary Space: O(1)
- Only two traversal pointers are used.
- No additional linked list or array is created.
*/
