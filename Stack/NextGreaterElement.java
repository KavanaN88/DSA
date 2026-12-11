package Stack;
import java.util.*;

public class NextGreaterElement {

    public static int[] nextGreaterElement(int[] nums1, int[] nums2) {

        Stack<Integer> stack = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        // Find next greater elements in nums2
        for (int num : nums2) {

            while (!stack.isEmpty() && num > stack.peek()) {

                int smaller = stack.pop();
                map.put(smaller, num);
            }

            stack.push(num);
        }

        // Find answers for nums1
        int[] answer = new int[nums1.length];

        for (int i = 0; i < nums1.length; i++) {

            answer[i] = map.getOrDefault(nums1[i], -1);
        }

        return answer;
    }

    public static void main(String[] args) {

        int[] nums1 = {4, 1, 2};
        int[] nums2 = {1, 3, 4, 2};

        int[] result = nextGreaterElement(nums1, nums2);

        System.out.println("nums1: " + Arrays.toString(nums1));
        System.out.println("nums2: " + Arrays.toString(nums2));

        System.out.println("Next Greater Elements: "
                           + Arrays.toString(result));
    }
}
