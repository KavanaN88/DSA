package CodeMatrix;
import java.util.Scanner;

public class PostfixEvaluation {

    static int top = -1;
    static int[] s = new int[20];

    // Push operation
    static void push(int item) {
        top = top + 1;
        s[top] = item;
    }

    // Pop operation
    static int pop() {
        int item = s[top];
        top = top - 1;
        return item;
    }

    // Power operation
    static int power(int base, int exponent) {
        int result = 1;

        for (int i = 0; i < exponent; i++) {
            result = result * base;
        }

        return result;
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int op1, op2, res;
        char symb;

        System.out.println("Enter a valid postfix expression:");
        String postfix = sc.next();

        for (int i = 0; i < postfix.length(); i++) {

            symb = postfix.charAt(i);

            if (Character.isDigit(symb)) {

                push(symb - '0');

            } else {

                op2 = pop();
                op1 = pop();

                switch (symb) {

                    case '+':
                        push(op1 + op2);
                        break;

                    case '-':
                        push(op1 - op2);
                        break;

                    case '*':
                        push(op1 * op2);
                        break;

                    case '/':
                        push(op1 / op2);
                        break;

                    case '%':
                        push(op1 % op2);
                        break;

                    case '^':
                    case '$':
                        push(power(op1, op2));
                        break;

                    default:
                        System.out.println("Invalid operator!");
                        sc.close();
                        return;
                }
            }
        }

        res = pop();

        System.out.println("\nResult = " + res);

        sc.close();
    }
}
