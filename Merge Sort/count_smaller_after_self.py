class Solution:

    def countSmaller(self, nums):

        n = len(nums)

        counts = [0] * n
        indexes = list(range(n))
        temp = [0] * n

        self.mergeSort(nums, indexes, temp, counts, 0, n - 1)

        return counts

    # Divide the array
    def mergeSort(self, nums, indexes, temp, counts, left, right):

        if left >= right:
            return

        mid = left + (right - left) // 2

        self.mergeSort(nums, indexes, temp, counts, left, mid)

        self.mergeSort(nums, indexes, temp, counts, mid + 1, right)

        self.merge(nums, indexes, temp, counts, left, mid, right)

    # Merge and count smaller elements
    def merge(self, nums, indexes, temp, counts, left, mid, right):

        i = left
        j = mid + 1
        k = left

        rightCount = 0

        while i <= mid and j <= right:

            if nums[indexes[j]] < nums[indexes[i]]:

                temp[k] = indexes[j]
                j += 1
                k += 1
                rightCount += 1

            else:

                counts[indexes[i]] += rightCount

                temp[k] = indexes[i]
                i += 1
                k += 1

        while i <= mid:

            counts[indexes[i]] += rightCount

            temp[k] = indexes[i]
            i += 1
            k += 1

        while j <= right:

            temp[k] = indexes[j]
            j += 1
            k += 1

        for p in range(left, right + 1):
            indexes[p] = temp[p]


# Test program
nums = [5, 2, 6, 1]

solution = Solution()

result = solution.countSmaller(nums)

print("Input:", nums)
print("Output:", result)
