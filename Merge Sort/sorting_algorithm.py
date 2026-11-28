# Function to merge two sorted halves
def merge(nums, left, mid, right):

    temp = []

    i = left
    j = mid + 1

    # Compare elements from both halves
    while i <= mid and j <= right:

        if nums[i] <= nums[j]:
            temp.append(nums[i])
            i += 1

        else:
            temp.append(nums[j])
            j += 1

    # Copy remaining left elements
    while i <= mid:
        temp.append(nums[i])
        i += 1

    # Copy remaining right elements
    while j <= right:
        temp.append(nums[j])
        j += 1

    # Copy sorted elements back to original array
    for k in range(len(temp)):
        nums[left + k] = temp[k]


# Function to divide the array
def mergeSort(nums, left, right):

    # Base condition
    if left >= right:
        return

    # Find middle index
    mid = left + (right - left) // 2

    # Sort left half
    mergeSort(nums, left, mid)

    # Sort right half
    mergeSort(nums, mid + 1, right)

    # Merge both halves
    merge(nums, left, mid, right)


# Main function
def main():

    nums = [5, 2, 3, 1]

    print("Original Array:", nums)

    mergeSort(nums, 0, len(nums) - 1)

    print("Sorted Array:", nums)


if __name__ == "__main__":
    main()
