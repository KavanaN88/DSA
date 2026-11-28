class ListNode:
    def __init__(self, val=0):
        self.val = val
        self.next = None


class Solution:

    # Merge two sorted linked lists
    def mergeTwoLists(self, a, b):

        dummy = ListNode(0)
        current = dummy

        while a and b:

            if a.val <= b.val:
                current.next = a
                a = a.next
            else:
                current.next = b
                b = b.next

            current = current.next

        if a:
            current.next = a

        if b:
            current.next = b

        return dummy.next

    # Divide and Conquer
    def mergeRange(self, lists, left, right):

        if left == right:
            return lists[left]

        mid = left + (right - left) // 2

        first = self.mergeRange(lists, left, mid)
        second = self.mergeRange(lists, mid + 1, right)

        return self.mergeTwoLists(first, second)

    # Main function
    def mergeKLists(self, lists):

        if not lists:
            return None

        return self.mergeRange(lists, 0, len(lists) - 1)


# Display linked list
def display(head):

    while head:
        print(head.val, end="")

        if head.next:
            print(" -> ", end="")

        head = head.next

    print()


# Create linked lists
l1 = ListNode(1)
l1.next = ListNode(4)
l1.next.next = ListNode(5)

l2 = ListNode(1)
l2.next = ListNode(3)
l2.next.next = ListNode(4)

l3 = ListNode(2)
l3.next = ListNode(6)

lists = [l1, l2, l3]

# Merge all lists
solution = Solution()
result = solution.mergeKLists(lists)

print("Merged Sorted Linked List:")
display(result)
