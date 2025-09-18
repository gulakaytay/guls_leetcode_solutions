/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
/*
class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}
*/

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;


        while (l1 != null || l2 != null || carry != 0) {
            int val1 = (l1 != null) ? l1.val : 0;
            int val2 = (l2 != null) ? l2.val : 0;

            int sum = val1 + val2 + carry;
            carry = sum / 10;
            int digit = sum % 10;

            current.next = new ListNode(digit);
            current = current.next;

            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next; 
        }

        return dummy.next;
    }
}

/*
class AddTwoNumbersTest {
    public static void main(String[] args) {
        Solution solution = new Solution();


        ListNode l1 = new ListNode(2, new ListNode(4, new ListNode(3)));
        ListNode l2 = new ListNode(5, new ListNode(6, new ListNode(4)));

        ListNode result1 = solution.addTwoNumbers(l1, l2);
        System.out.print("Test 1 - Expected [7,0,8]: ");
        printList(result1);


        ListNode l1_2 = new ListNode(0);
        ListNode l2_2 = new ListNode(0);

        ListNode result2 = solution.addTwoNumbers(l1_2, l2_2);
        System.out.print("Test 2 - Expected [0]: ");
        printList(result2);



        ListNode l1_test3 = new ListNode(9, new ListNode(9, new ListNode(9,
                      new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9)))))));
        ListNode l2_test3 = new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9))));

        ListNode result3 = solution.addTwoNumbers(l1_2, l2_2);
        System.out.print("Test 3 - Expected [8,9,9,9,0,0,0,1]: ");
        printList(result3);
    }

    public static void printList(ListNode head) {
        System.out.print("[");
        while (head != null) {
            System.out.print(head.val);
            if (head.next != null) {
                System.out.print(",");
            }
            head = head.next;
        }
        System.out.println("]");
    }
}
*/






















