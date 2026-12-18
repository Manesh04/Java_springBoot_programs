package NeetCode150_LeetCode.add_two_numbers;

public class AddTwoNumbers_P2 {

    public static void main(String[] args) {

        ListNode l1 = createList(new int[]{9,9,9});
        ListNode l2 = createList(new int[]{1});

        // 🔥 CALL METHOD
        ListNode result = addTwoNumbers(l1, l2);

        // 🔥 PRINT RESULT
        printList(result);
    }

    private static void printList(ListNode result) {
        while (result != null){
            System.out.print(result.val+" ");
            result = result.next;
        }
        System.out.println();
    }

    public static ListNode createList(int[] arr) {
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for (int num : arr) {
            current.next = new ListNode(num);
            current = current.next;
        }

        return dummy.next;
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {
            int sum = carry;

            if (l1 != null) {
                sum = sum + l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum = sum + l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;
            current.next = new ListNode(sum % 10);
            current = current.next;

        }

        return dummy.next;
    }
}
