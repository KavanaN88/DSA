
public class SortLinkedList {

    // Node structure
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // Find middle and sort linked list
    public static ListNode sortList(ListNode head) {

        // Base condition
        if (head == null || head.next == null) {
            return head;
        }

        // Slow and fast pointers
        ListNode slow = head;
        ListNode fast = head.next;

        // Find middle node
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Split linked list
        ListNode right = slow.next;
        slow.next = null;

        // Sort both halves
        ListNode leftSorted = sortList(head);
        ListNode rightSorted = sortList(right);

        // Merge both sorted halves
        return merge(leftSorted, rightSorted);
    }

    // Merge two sorted linked lists
    public static ListNode merge(ListNode left, ListNode right) {

        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        while (left != null && right != null) {

            if (left.val <= right.val) {
                current.next = left;
                left = left.next;
            } else {
                current.next = right;
                right = right.next;
            }

            current = current.next;
        }

        // Attach remaining nodes
        if (left != null) {
            current.next = left;
        }

        if (right != null) {
            current.next = right;
        }

        return dummy.next;
    }

    // Display linked list
    public static void display(ListNode head) {

        while (head != null) {
            System.out.print(head.val);

            if (head.next != null) {
                System.out.print(" -> ");
            }

            head = head.next;
        }

        System.out.println(" -> NULL");
    }

    // Main method
    public static void main(String[] args) {

        // Create linked list
        ListNode head = new ListNode(4);
        head.next = new ListNode(2);
        head.next.next = new ListNode(1);
        head.next.next.next = new ListNode(3);

        System.out.println("Original Linked List:");
        display(head);

        // Sort linked list
        head = sortList(head);

        System.out.println("Sorted Linked List:");
        display(head);
    }
}
