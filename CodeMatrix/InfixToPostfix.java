package CodeMatrix;
import java.util.Scanner;

public class InfixToPostfix {

    static char[] stack = new char[30];
    static int top = -1;

    static String infix;
    static StringBuilder postfix = new StringBuilder();

    static void push(char item) {
        top++;
        stack[top] = item;
    }

    static char pop() {
        char item = stack[top];
        top--;
        return item;
    }

    static int prec(char symb) {
        switch (symb) {
            case '#':
                return -1;

            case '(':
            case ')':
                return 0;

            case '+':
            case '-':
                return 1;

            case '*':
            case '/':
            case '%':
                return 2;

            case '^':
            case '$':
                return 3;

            default:
                return -1;
        }
    }

    static void evaluate() {
        char symb, temp;

        top = -1;
        postfix.setLength(0);

        push('#');

        for (int i = 0; i < infix.length(); i++) {
            symb = infix.charAt(i);

            switch (symb) {
                case '(':
                    push(symb);
                    break;

                case ')':
                    temp = pop();

                    while (temp != '(') {
                        postfix.append(temp);
                        temp = pop();
                    }
                    break;

                case '+':
                case '-':
                case '*':
                case '/':
                case '%':
                case '^':
                case '$':

                    while (prec(stack[top]) >= prec(symb)) {
                        temp = pop();
                        postfix.append(temp);
                    }

                    push(symb);
                    break;

                default:
                    postfix.append(symb);
            }
        }

        while (top > 0) {
            temp = pop();
            postfix.append(temp);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the valid infix expression: ");
        infix = sc.next();

        evaluate();

        System.out.println("\nThe entered infix expression is:");
        System.out.println(infix);

        System.out.println("\nThe corresponding postfix expression is:");
        System.out.println(postfix);

        sc.close();
    }
}
