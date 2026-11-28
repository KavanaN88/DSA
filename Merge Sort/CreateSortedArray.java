import java.util.Arrays;

public class CreateSortedArray {

    static final int MOD = 1_000_000_007;

    // Fenwick Tree query
    public static int query(int[] bit, int index) {

        int sum = 0;

        while (index > 0) {

            sum += bit[index];

            index -= index & -index;
        }

        return sum;
    }

    // Fenwick Tree update
    public static void update(int[] bit, int index) {

        while (index < bit.length) {

            bit[index]++;

            index += index & -index;
        }
    }

    // Calculate minimum insertion cost
    public static int createSortedArray(int[] instructions) {

        int[] bit = new int[100001];

        long totalCost = 0;

        for (int i = 0; i < instructions.length; i++) {

            int x = instructions[i];

            // Count smaller elements
            int smaller = query(bit, x - 1);

            // Count greater elements
            int greater = i - query(bit, x);

            // Calculate insertion cost
            totalCost += Math.min(smaller, greater);

            totalCost %= MOD;

            // Insert current element
            update(bit, x);
        }

        return (int) totalCost;
    }

    // Main method
    public static void main(String[] args) {

        int[] nums1 = {1, 5, 6, 2};

        System.out.println("Input: " +
                Arrays.toString(nums1));

        System.out.println("Total Cost: " +
                createSortedArray(nums1));

        int[] nums2 = {1, 2, 3, 6, 5, 4};

        System.out.println("Input: " +
                Arrays.toString(nums2));

        System.out.println("Total Cost: " +
                createSortedArray(nums2));

        int[] nums3 = {1, 3, 3, 3, 2, 4, 2, 1, 2};

        System.out.println("Input: " +
                Arrays.toString(nums3));

        System.out.println("Total Cost: " +
                createSortedArray(nums3));
    }
}
