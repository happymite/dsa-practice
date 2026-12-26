
package linkedlist;
// Problem: Search an element in a Linked List
// Platform: GeeksforGeeks
// Topic: Linked List / Recursion
class SearchNode {
    int data;
    SearchNode next;

    SearchNode(int data) {
        this.data = data;
        this.next = null;
    }
}

public class search{
    public static boolean searchKey(SearchNode head, int key) {
 // Base Case 1: If head becomes null, we have reached the end of the linked list without finding the key
        if (head == null) {
            return false;
        }
        // Base Case 2: If the current node contains the key,
        // the element is found, so return true
        if (head.data == key) {
            return true;
        }
        // Recursive Case: Move to the next node and search again
        // Each recursive call checks one node
        return searchKey(head.next, key);
    }



    public static void main(String[] args) {
        // Creating a linked list: 10 -> 20 -> 30 -> 40 -> null
        SearchNode head = new SearchNode(10);
        head.next = new SearchNode(20);
        head.next.next = new SearchNode(30);
        head.next.next.next = new SearchNode(40);
        int key = 50;
        // Calling the search function
        System.out.println(searchKey(head, key));
    }
}

/*
 * Dry Run:
 *
 * Linked List: 10 -> 20 -> 30 -> 40 -> null
 * Key = 30
 *
 * Call 1: head.data = 10, not equal to 30
 *         Call searchKey(head.next, 30)
 *
 * Call 2: head.data = 20, not equal to 30
 *         Call searchKey(head.next, 30)
 *
 * Call 3: head.data = 30, key found
 *         Return true
 *
 * Final Output: true
 *
 * Important Concepts:
 * 1. Base Case: Stops recursion when the key is found
 *    or the end of the list is reached.
 * 2. Recursive Case: Calls the same function for the next node.
 * 3. Recursion Stack: Every function call waits for the next call
 *    to return its result.
 *
 * Edge Cases:
 * - Empty linked list: Returns false.
 * - Key in first node: Returns true immediately.
 * - Key not present: Returns false.
 *
 * Time Complexity: O(n) - In the worst case, all nodes are visited.
 * Space Complexity: O(n) - Recursive calls occupy the call stack.
 */