
package linkedlist;

public class reverselinkedlist {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }
    public static ListNode reverseList(ListNode head) {
        // Handle empty linked list
        if (head == null) {
            return head;
        }
        // Three pointers used for reversing
        ListNode prev = null;
        ListNode p = head;
        // Traverse the entire linked list
        while (p != null) {

            // Important: Save it before changing p.next
            ListNode next = p.next;
            // STEP 2: Reverse the current node's link
            p.next = prev;
            prev = p;
            p = next;
        }
        // prev points to the new head
        return prev;
    }

    // Display linked list
    static void printList(ListNode head) {
        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        // Creating linked list: 1 -> 2 -> 3 -> 4 -> null
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);

        System.out.println("Original Linked List:");
        printList(head);

        head = reverseList(head);

        System.out.println("Reversed Linked List:");
        printList(head);

        // Expected Output:
        // Original: 1 -> 2 -> 3 -> 4 -> null
        // Reversed: 4 -> 3 -> 2 -> 1 -> null
    }
}

/*
==================================================
                  DRY RUN
==================================================

Input:
1 -> 2 -> 3 -> null

Initially:
prev = null
p = 1

ITERATION 1:

next = 2
p.next = prev       // 1 -> null
prev = 1
p = 2

Reversed portion:
1 -> null

ITERATION 2:

next = 3
p.next = prev       // 2 -> 1 -> null
prev = 2
p = 3

Reversed portion:
2 -> 1 -> null

ITERATION 3:

next = null
p.next = prev       // 3 -> 2 -> 1 -> null
prev = 3
p = null

Loop terminates.

Final linked list:
3 -> 2 -> 1 -> null

==================================================
             THREE-POINTER CONCEPT
==================================================

1. prev:
   Points to the previously reversed node.

2. p (current):
   Points to the node currently being processed.

3. next:
   Temporarily saves the original next node.

IMPORTANT ORDER:

1. Save next node.
2. Reverse current link.
3. Move prev forward.
4. Move current forward.

Never reverse p.next before saving the original next node.
Otherwise, you lose access to the remaining linked list.

==================================================
                 EDGE CASES
==================================================

1. Empty list:
   Input:  null
   Output: null

2. Single node:
   Input:  1 -> null
   Output: 1 -> null

3. Two nodes:
   Input:  1 -> 2 -> null
   Output: 2 -> 1 -> null

4. Multiple nodes:
   Input:  1 -> 2 -> 3 -> 4 -> null
   Output: 4 -> 3 -> 2 -> 1 -> null

==================================================
             COMPLEXITY ANALYSIS
==================================================

Time Complexity: O(n)
- Every node is visited exactly once.

Auxiliary Space: O(1)
- Only three pointers are used.
- No additional linked list or array is created.

==================================================
              KEY INTERVIEW POINT
==================================================

Iterative linked list reversal uses three pointers:
prev, current and next.

The most important step is saving the next node
before reversing the current node's link.
*/
