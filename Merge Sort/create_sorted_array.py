class CreateSortedArray:

    MOD = 10**9 + 7

    # Fenwick Tree query
    def query(self, bit, index):

        total = 0

        while index > 0:

            total += bit[index]

            index -= index & -index

        return total

    # Fenwick Tree update
    def update(self, bit, index):

        while index < len(bit):

            bit[index] += 1

            index += index & -index

    # Calculate minimum insertion cost
    def createSortedArray(self, instructions):

        bit = [0] * 100001

        totalCost = 0

        for i, x in enumerate(instructions):

            # Count smaller elements
            smaller = self.query(bit, x - 1)

            # Count greater elements
            greater = i - self.query(bit, x)

            # Calculate insertion cost
            totalCost += min(smaller, greater)

            totalCost %= self.MOD

            # Insert current element
            self.update(bit, x)

        return totalCost


# Main program
solution = CreateSortedArray()

nums1 = [1, 5, 6, 2]
print("Input:", nums1)
print("Total Cost:", solution.createSortedArray(nums1))

nums2 = [1, 2, 3, 6, 5, 4]
print("Input:", nums2)
print("Total Cost:", solution.createSortedArray(nums2))

nums3 = [1, 3, 3, 3, 2, 4, 2, 1, 2]
print("Input:", nums3)
print("Total Cost:", solution.createSortedArray(nums3))
