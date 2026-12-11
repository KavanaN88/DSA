package Stack;
import java.util.Stack;

public class TrappingRainWater {

    public static int trap(int[] height) {

        Stack<Integer> stack = new Stack<>();

        int water = 0;

        for (int i = 0; i < height.length; i++) {

            while (!stack.isEmpty() &&
                   height[i] > height[stack.peek()]) {

                int bottom = stack.pop();

                if (stack.isEmpty()) {
                    break;
                }

                int left = stack.peek();

                int distance = i - left - 1;

                int boundedHeight =
                    Math.min(height[i], height[left]) - height[bottom];

                water += distance * boundedHeight;
            }

            stack.push(i);
        }

        return water;
    }

    public static void main(String[] args) {

        int[] height = {
            0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1
        };

        int result = trap(height);

        System.out.println("Trapped Rain Water: " + result);
    }
}
