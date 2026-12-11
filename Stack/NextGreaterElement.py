def nextGreaterElement(nums1, nums2):

    stack = []
    next_greater = {}

    # Find next greater elements in nums2
    for num in nums2:

        while stack and num > stack[-1]:
            smaller = stack.pop()
            next_greater[smaller] = num

        stack.append(num)

    # Find answers for nums1
    answer = []

    for num in nums1:
        answer.append(next_greater.get(num, -1))

    return answer


# Main program
nums1 = [4, 1, 2]
nums2 = [1, 3, 4, 2]

result = nextGreaterElement(nums1, nums2)

print("nums1:", nums1)
print("nums2:", nums2)
print("Next Greater Elements:", result)
