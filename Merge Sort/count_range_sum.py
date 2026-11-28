class CountRangeSum:

    def countRangeSum(self, nums, lower, upper):

        n = len(nums)

        # Create prefix sum array
        prefix = [0] * (n + 1)

        for i in range(n):
            prefix[i + 1] = prefix[i] + nums[i]

        temp = [0] * (n + 1)

        return self.mergeSort(
            prefix, temp, 0, n, lower, upper
        )

    # Divide and conquer
    def mergeSort(self, prefix, temp,
                  left, right, lower, upper):

        if left >= right:
            return 0

        mid = left + (right - left) // 2

        count = 0

        # Count ranges in left half
        count += self.mergeSort(
            prefix, temp, left, mid, lower, upper
        )

        # Count ranges in right half
        count += self.mergeSort(
            prefix, temp, mid + 1, right, lower, upper
        )

        # Count cross-half ranges
        low = mid + 1
        high = mid + 1

        for i in range(left, mid + 1):

            while (low <= right and
                   prefix[low] - prefix[i] < lower):
                low += 1

            while (high <= right and
                   prefix[high] - prefix[i] <= upper):
                high += 1

            count += high - low

        # Merge sorted halves
        i = left
        j = mid + 1
        k = left

        while i <= mid and j <= right:

            if prefix[i] <= prefix[j]:
                temp[k] = prefix[i]
                i += 1
            else:
                temp[k] = prefix[j]
                j += 1

            k += 1

        while i <= mid:
            temp[k] = prefix[i]
            i += 1
            k += 1

        while j <= right:
            temp[k] = prefix[j]
            j += 1
            k += 1

        # Copy temporary array back
        for p in range(left, right + 1):
            prefix[p] = temp[p]

        return count


# Main program
solution = CountRangeSum()

nums1 = [-2, 5, -1]

lower1 = -2
upper1 = 2

print("Input:", nums1)
print("Lower:", lower1)
print("Upper:", upper1)

print("Count of Range Sum:",
      solution.countRangeSum(nums1, lower1, upper1))

print()

nums2 = [0]

print("Input:", nums2)

print("Count of Range Sum:",
      solution.countRangeSum(nums2, 0, 0))
