def nextGreaterElements(nums):

    n = len(nums)

    answer = [-1] * n
    stack = []

    # Traverse the array twice
    for i in range(2 * n):

        index = i % n

        # Find the next greater element
        while stack and nums[index] > nums[stack[-1]]:

            previous_index = stack.pop()

            answer[previous_index] = nums[index]

        # Push indexes only during first traversal
        if i < n:
            stack.append(index)

    return answer


# Main program
nums = [1, 2, 1]

result = nextGreaterElements(nums)

print("Input:", nums)
print("Next Greater Elements:", result)
