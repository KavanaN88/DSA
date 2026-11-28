import java.util.Arrays;

public class ReversePairs {

    // Count reverse pairs using Merge Sort
    public static int reversePairs(int[] nums) {

        int[] temp = new int[nums.length];

        return mergeSort(nums, temp, 0, nums.length - 1);
    }

    // Divide the array
    public static int mergeSort(
            int[] nums, int[] temp, int left, int right) {

        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;

        int count = 0;

        // Count pairs in left half
        count += mergeSort(nums, temp, left, mid);

        // Count pairs in right half
        count += mergeSort(nums, temp, mid + 1, right);

        // Count cross-half reverse pairs
        int j = mid + 1;

        for (int i = left; i <= mid; i++) {

            while (j <= right &&
                   (long) nums[i] > 2L * nums[j]) {

                j++;
            }

            count += j - (mid + 1);
        }

        // Merge the sorted halves
        merge(nums, temp, left, mid, right);

        return count;
    }

    // Merge two sorted halves
    public static void merge(
            int[] nums, int[] temp,
            int left, int mid, int right) {

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {

            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = nums[i++];
        }

        while (j <= right) {
            temp[k++] = nums[j++];
        }

        for (int p = left; p <= right; p++) {
            nums[p] = temp[p];
        }
    }

    // Main method
    public static void main(String[] args) {

        int[] nums1 = {1, 3, 2, 3, 1};

        System.out.println("Input: " +
                Arrays.toString(nums1));

        System.out.println("Reverse Pairs: " +
                reversePairs(nums1));

        int[] nums2 = {2, 4, 3, 5, 1};

        System.out.println("Input: " +
                Arrays.toString(nums2));

        System.out.println("Reverse Pairs: " +
                reversePairs(nums2));
    }
}
