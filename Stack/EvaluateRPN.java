package Stack;

import java.util.Stack;

public class EvaluateRPN {

    public static int evalRPN(String[] tokens) {

        Stack<Integer> stack = new Stack<>();

        for (String ch : tokens) {

            if (!ch.equals("+") &&
                !ch.equals("-") &&
                !ch.equals("*") &&
                !ch.equals("/")) {

                stack.push(Integer.parseInt(ch));

            } else {

                int b = stack.pop();
                int a = stack.pop();

                int result = 0;

                switch (ch) {

                    case "+":
                        result = a + b;
                        break;

                    case "-":
                        result = a - b;
                        break;

                    case "*":
                        result = a * b;
                        break;

                    case "/":
                        result = a / b;
                        break;
                }

                stack.push(result);
            }
        }

        return stack.peek();
    }

    public static void main(String[] args) {

        String[] tokens = {"2", "1", "+", "3", "*"};

        int result = evalRPN(tokens);

        System.out.println("Result: " + result);
    }
}
