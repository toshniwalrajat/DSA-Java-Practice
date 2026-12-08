
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        // Create a sentinel/dummy node to start
        ListNode returnNode = new ListNode(Integer.MIN_VALUE);

        // Create a copy of this node to iterate
        ListNode headNode = returnNode;

        // Traverse until one of the lists reaches the end
        while (list1 != null && list2 != null) {

            // Compare the values of both lists
            if (list1.val <= list2.val) {

                returnNode.next = list1;

                list1 = list1.next;

            } else {

                returnNode.next = list2;

                list2 = list2.next;
            }

            // Move the pointer forward
            returnNode = returnNode.next;
        }

        // Append the remaining list
        if (list1 == null) {

            returnNode.next = list2;

        } else if (list2 == null) {

            returnNode.next = list1;
        }

        // Return the next node after the dummy node
        return headNode.next;
    }
}
