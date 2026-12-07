
import java.util.Stack;

class Solution {
    public ListNode reverseList(ListNode head) {

        // Step 1: Create a Stack to store node values
        Stack<Integer> valueStack = new Stack<>();

        // Step 2: Traverse the linked list and push values
        while (head != null) {

            valueStack.push(head.val);

            head = head.next;
        }

        // Step 3: Create a dummy node
        ListNode reversedList = new ListNode(Integer.MIN_VALUE);

        // Pointer to build the reversed linked list
        ListNode ptr = reversedList;

        // Step 4: Pop values from stack and create new nodes
        while (!valueStack.isEmpty()) {

            ptr.next = new ListNode(valueStack.pop());

            ptr = ptr.next;
        }

        // Step 5: Return the reversed linked list
        return reversedList.next;
    }
}
