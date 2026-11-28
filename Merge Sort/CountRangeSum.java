import java.util.Arrays;

public class CountRangeSum {

    // Calculate number of valid range sums
    public static int countRangeSum(
            int[] nums, int lower, int upper) {

        int n = nums.length;

        // Create prefix sum array
        long[] prefix = new long[n + 1];

        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        long[] temp = new long[n + 1];

        return (int) mergeSort(
                prefix, temp, 0, n, lower, upper);
    }

    // Divide and conquer
    public static long mergeSort(
            long[] prefix, long[] temp,
            int left, int right,
            int lower, int upper) {

        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;

        long count = 0;

        // Count ranges in left half
        count += mergeSort(
                prefix, temp, left, mid, lower, upper);

        // Count ranges in right half
        count += mergeSort(
                prefix, temp, mid + 1, right, lower, upper);

        // Count cross-half ranges
        int low = mid + 1;
        int high = mid + 1;

        for (int i = left; i <= mid; i++) {

            while (low <= right &&
                    prefix[low] - prefix[i] < lower) {
                low++;
            }

            while (high <= right &&
                    prefix[high] - prefix[i] <= upper) {
                high++;
            }

            count += high - low;
        }

        // Merge sorted halves
        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {

            if (prefix[i] <= prefix[j]) {
                temp[k++] = prefix[i++];
            } else {
                temp[k++] = prefix[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = prefix[i++];
        }

        while (j <= right) {
            temp[k++] = prefix[j++];
        }

        // Copy temporary array back
        for (int p = left; p <= right; p++) {
            prefix[p] = temp[p];
        }

        return count;
    }

    // Main method
    public static void main(String[] args) {

        int[] nums1 = {-2, 5, -1};

        int lower1 = -2;
        int upper1 = 2;

        System.out.println("Input: " +
                Arrays.toString(nums1));

        System.out.println("Lower: " + lower1);
        System.out.println("Upper: " + upper1);

        System.out.println("Count of Range Sum: " +
                countRangeSum(nums1, lower1, upper1));

        System.out.println();

        int[] nums2 = {0};

        System.out.println("Input: " +
                Arrays.toString(nums2));

        System.out.println("Count of Range Sum: " +
                countRangeSum(nums2, 0, 0));
    }
}
