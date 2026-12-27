
package linkedlist;

// LeetCode 234: Palindrome Linked List
public class PalindromeLinkedList {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static boolean isPalindrome(ListNode head) {

        // Step 1: Handle an empty list
        if (head == null) {
            return true;
        }

        // Step 2: Find the middle using slow and fast pointers
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 3: Skip the middle node if the list has odd length
        ListNode curr;

        if (fast != null) {
            curr = slow.next;
        } else {
            curr = slow;
        }

        // Step 4: Reverse the second half of the linked list
        ListNode prev = null;

        while (curr != null) {
            ListNode next = curr.next; // Save next node
            curr.next = prev;          // Reverse link
            prev = curr;               // Move prev
            curr = next;               // Move curr
        }

        // Step 5: Compare first half with reversed second half
        ListNode first = head;
        ListNode second = prev;

        while (second != null) {
            if (first.val != second.val) {
                return false;
            }

            first = first.next;
            second = second.next;
        }

        return true;
    }

    // Print linked list
    static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " -> ");
            head = head.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        // Example: 1 -> 2 -> 3 -> 2 -> 1
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(2);
        head.next.next.next.next = new ListNode(1);

        System.out.println("Original List:");
        printList(head);

        System.out.println("Is Palindrome: " + isPalindrome(head));
    }
}
