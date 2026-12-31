package LinkedList;

public class DeleteElementsol1 {
    public class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public ListNode removeElements(ListNode head, int val) {
        ListNode temp = head;
        ListNode prev = null;
        if (head == null || (head.next == null && head.val == val)) {
            return null;
        }
        while (temp != null) {
            if (temp.val == val) {
                if (prev == null) {
                    head = head.next;
                } else {
                    prev.next = temp.next;
                }
            } else {
                prev = temp;
            }
            temp = temp.next;
        }
        return head;
    }
}
