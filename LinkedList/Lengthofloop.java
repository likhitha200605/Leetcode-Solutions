package LinkedList;

public class Lengthofloop {
    class Node {
        int data;
        Node next;

        Node(int x) {
            data = x;
            next = null;
        }
    }

    public int lengthOfLoop(Node head) {
        // code here
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return MeetingPoint(slow);
            }
        }
        return 0;
    }

    public int MeetingPoint(Node head) {
        Node temp = head;
        int count = 1;
        temp = temp.next;
        while (temp != head) {
            count++;
            temp = temp.next;
        }
        return count;
    }
}
