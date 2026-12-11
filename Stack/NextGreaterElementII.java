package Stack;
import java.util.*;

public class NextGreaterElementII {

    public static int[] nextGreaterElements(int[] nums) {

        int n = nums.length;

        int[] answer = new int[n];
        Arrays.fill(answer, -1);

        Stack<Integer> stack = new Stack<>();

        // Traverse the array twice
        for (int i = 0; i < 2 * n; i++) {

            int index = i % n;

            // Find the next greater element
            while (!stack.isEmpty() &&
                   nums[index] > nums[stack.peek()]) {

                int previousIndex = stack.pop();

                answer[previousIndex] = nums[index];
            }

            // Push indexes only during first traversal
            if (i < n) {
                stack.push(index);
            }
        }

        return answer;
    }

    public static void main(String[] args) {

        int[] nums = {1, 2, 1};

        int[] result = nextGreaterElements(nums);

        System.out.println("Input: " + Arrays.toString(nums));

        System.out.println("Next Greater Elements: "
                           + Arrays.toString(result));
    }
}
