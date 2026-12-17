
class ListNode:
    def __init__(self, val=0):
        self.val = val
        self.next = None


class SwapPairs:

    def swapPairs(self, head):

        dummy = ListNode(0)
        dummy.next = head

        current = dummy

        while current.next and current.next.next:

            first = current.next
            second = first.next

            first.next = second.next
            second.next = first
            current.next = second

            current = first

        return dummy.next


def createList(arr):
    dummy = ListNode(0)
    current = dummy

    for value in arr:
        current.next = ListNode(value)
        current = current.next

    return dummy.next


def display(head):
    while head:
        print(head.val, end="")

        if head.next:
            print(" -> ", end="")

        head = head.next

    print()


# Main program
solution = SwapPairs()

head = createList([1, 2, 3, 4])

print("Original List:")
display(head)

result = solution.swapPairs(head)

print("After Swapping:")
display(result)
