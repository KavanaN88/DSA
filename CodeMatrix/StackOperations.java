package CodeMatrix;
import java.util.Scanner;

public class StackOperations {

    static final int MAX = 3;
    static int[] s = new int[MAX];
    static int top = -1;

    // Push operation
    static void push(int item) {

        if (top == MAX - 1) {
            System.out.println("\n-----------Stack overflow-----------");
            return;
        }

        top = top + 1;
        s[top] = item;
    }

    // Pop operation
    static int pop() {

        int item;

        if (top == -1) {
            System.out.println("\n-----------Stack underflow-----------");
            return -1;
        }

        item = s[top];
        top = top - 1;

        return item;
    }

    // Display operation
    static void display() {

        if (top == -1) {
            System.out.println("\n-----------Stack is empty-----------");
            return;
        }

        System.out.println("\nStack elements are:");

        for (int i = top; i >= 0; i--) {
            System.out.println("| " + s[i] + " |");
        }
    }

    // Palindrome operation
    static void palindrome() {

        int flag = 1;

        if (top == -1) {
            System.out.println("\n-----------Stack is empty-----------");
            return;
        }

        System.out.println("\nStack content are:");

        for (int i = top; i >= 0; i--) {
            System.out.println("| " + s[i] + " |");
        }

        System.out.println("\nReverse of stack content are:");

        for (int i = 0; i <= top; i++) {
            System.out.println("| " + s[i] + " |");
        }

        for (int i = 0; i <= top / 2; i++) {

            if (s[i] != s[top - i]) {
                flag = 0;
                break;
            }
        }

        if (flag == 1) {
            System.out.println("\nIt is palindrome number");
        } else {
            System.out.println("\nIt is not a palindrome number");
        }
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice, item;

        while (true) {

            System.out.println("\n\n-----------Menu----------- : ");
            System.out.println("=>1.Push an Element to Stack and Overflow demo");
            System.out.println("=>2.Pop an Element from Stack and Underflow demo");
            System.out.println("=>3.Palindrome demo");
            System.out.println("=>4.Display");
            System.out.println("=>5.Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("\nEnter an element to be pushed: ");
                    item = sc.nextInt();
                    push(item);
                    break;

                case 2:
                    item = pop();

                    if (item != -1) {
                        System.out.println("\nElement popped is: " + item);
                    }
                    break;

                case 3:
                    palindrome();
                    break;

                case 4:
                    display();
                    break;

                case 5:
                    System.out.println("\nExiting program...");
                    sc.close();
                    return;

                default:
                    System.out.println("\nPlease enter valid choice");
                    break;
            }
        }
    }
}
