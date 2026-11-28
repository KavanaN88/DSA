import java.util.Arrays;

public class SortingAlgorithm {

    // Function to merge two sorted halves
    public static void merge(int[] nums, int left, int mid, int right) {

        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        // Compare elements from both halves
        while (i <= mid && j <= right) {

            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }

        // Copy remaining left elements
        while (i <= mid) {
            temp[k++] = nums[i++];
        }

        // Copy remaining right elements
        while (j <= right) {
            temp[k++] = nums[j++];
        }

        // Copy sorted elements back to original array
        for (int x = 0; x < temp.length; x++) {
            nums[left + x] = temp[x];
        }
    }

    // Function to divide the array
    public static void mergeSort(int[] nums, int left, int right) {

        // Base condition
        if (left >= right) {
            return;
        }

        // Find middle index
        int mid = left + (right - left) / 2;

        // Sort left half
        mergeSort(nums, left, mid);

        // Sort right half
        mergeSort(nums, mid + 1, right);

        // Merge both halves
        merge(nums, left, mid, right);
    }

    // Main function
    public static void main(String[] args) {

        int[] nums = {5, 2, 3, 1};

        System.out.println("Original Array: " +
                Arrays.toString(nums));

        mergeSort(nums, 0, nums.length - 1);

        System.out.println("Sorted Array: " +
                Arrays.toString(nums));
    }
}
