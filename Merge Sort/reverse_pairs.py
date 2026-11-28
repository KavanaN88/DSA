class ReversePairs:

    def reversePairs(self, nums):

        temp = [0] * len(nums)

        return self.mergeSort(nums, temp, 0, len(nums) - 1)

    # Divide the array
    def mergeSort(self, nums, temp, left, right):

        if left >= right:
            return 0

        mid = left + (right - left) // 2

        count = 0

        # Count pairs in left half
        count += self.mergeSort(nums, temp, left, mid)

        # Count pairs in right half
        count += self.mergeSort(nums, temp, mid + 1, right)

        # Count cross-half reverse pairs
        j = mid + 1

        for i in range(left, mid + 1):

            while j <= right and nums[i] > 2 * nums[j]:
                j += 1

            count += j - (mid + 1)

        # Merge the sorted halves
        self.merge(nums, temp, left, mid, right)

        return count

    # Merge two sorted halves
    def merge(self, nums, temp, left, mid, right):

        i = left
        j = mid + 1
        k = left

        while i <= mid and j <= right:

            if nums[i] <= nums[j]:
                temp[k] = nums[i]
                i += 1
            else:
                temp[k] = nums[j]
                j += 1

            k += 1

        while i <= mid:
            temp[k] = nums[i]
            i += 1
            k += 1

        while j <= right:
            temp[k] = nums[j]
            j += 1
            k += 1

        for p in range(left, right + 1):
            nums[p] = temp[p]


# Main program
solution = ReversePairs()

nums1 = [1, 3, 2, 3, 1]

print("Input:", nums1)
print("Reverse Pairs:", solution.reversePairs(nums1))

nums2 = [2, 4, 3, 5, 1]

print("Input:", nums2)
print("Reverse Pairs:", solution.reversePairs(nums2))
