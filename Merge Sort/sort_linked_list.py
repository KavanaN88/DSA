# Node structure
class ListNode:

    def __init__(self, val=0, next=None):
        self.val = val
        self.next = next


class SortLinkedList:

    # Find middle and sort linked list
    def sortList(self, head):

        # Base condition
        if head is None or head.next is None:
            return head

        # Slow and fast pointers
        slow = head
        fast = head.next

        # Find middle node
        while fast and fast.next:
            slow = slow.next
            fast = fast.next.next

        # Split linked list
        right = slow.next
        slow.next = None

        # Sort both halves
        leftSorted = self.sortList(head)
        rightSorted = self.sortList(right)

        # Merge sorted halves
        return self.merge(leftSorted, rightSorted)

    # Merge two sorted linked lists
    def merge(self, left, right):

        dummy = ListNode(0)
        current = dummy

        while left and right:

            if left.val <= right.val:
                current.next = left
                left = left.next

            else:
                current.next = right
                right = right.next

            current = current.next

        # Attach remaining nodes
        if left:
            current.next = left

        if right:
            current.next = right

        return dummy.next


# Display linked list
def display(head):

    while head:
        print(head.val, end=" -> ")
        head = head.next

    print("NULL")


# Main program
if __name__ == "__main__":

    # Create linked list
    head = ListNode(4)
    head.next = ListNode(2)
    head.next.next = ListNode(1)
    head.next.next.next = ListNode(3)

    solution = SortLinkedList()

    print("Original Linked List:")
    display(head)

    # Sort linked list
    head = solution.sortList(head)

    print("Sorted Linked List:")
    display(head)
