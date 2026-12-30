package linkedlist;

public class addTwoNUmbers {
    
/*
 * LeetCode 2: Add Two Numbers
 *
 * Approach:
 * - Digits are already stored in reverse order.
 * - Traverse both lists simultaneously.
 * - Add digits along with carry.
 * - Build result using dummy and tail pointers.
 *
 * Initial mistakes:
 * 1. Reversed lists unnecessarily.
 * 2. Moved pointers before extracting values.
 * 3. Used nested if conditions instead of independent checks.
 * 4. Didn't reset a and b in every iteration.
 * 
       int a=0;
       int b=0;
       while(p1!=null||p2!=null||carry!=0){
        if(p1!=null){
          
             a= p1.val;
              p1=p1.next;

            if(p2!=null){
            
             b= p2.val;
                    p2=p2.next;
            }


 * 5. Tried traversing the result list for every insertion.
 *
 * Critical points:
 * - Missing node value = 0.
 * - digit = sum % 10
 * - carry = sum / 10
 * - Include carry in loop condition.
 * - Use dummy + tail for O(1) insertion.
 */

class Solution {
    public Node addTwoNumbers(Node l1, Node l2) {

        Node p1 = l1;
        Node p2 = l2;

        int carry = 0;

        Node dummy = new Node(-1);
        Node tail = dummy;

        while (p1 != null || p2 != null || carry != 0) {

            int a = 0;
            int b = 0;

            if (p1 != null) {
                a = p1.val;
                p1 = p1.next;
            }

            if (p2 != null) {
                b = p2.val;
                p2 = p2.next;
            }

            int sum = a + b + carry;

            int digit = sum % 10;
            carry = sum / 10;

            tail.next = new Node(digit);
            tail = tail.next;
        }

        return dummy.next;
    }
}

/*
 * Time: O(max(m,n))
 * Space: O(max(m,n))
 *
 * Key learning:
 * Simultaneous traversal + carry handling +
 * dummy node + tail pointer.
 */

}
