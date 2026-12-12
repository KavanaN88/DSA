import java.util.Stack;
import java.util.Scanner;

public class DecodeString {

    public static String decodeString(String s) {

        Stack<Integer> countStack = new Stack<>();
        Stack<String> stringStack = new Stack<>();

        String currentString = "";
        int number = 0;

        for (char ch : s.toCharArray()) {

            if (Character.isDigit(ch)) {
                number = number * 10 + (ch - '0');
            }

            else if (ch == '[') {
                countStack.push(number);
                stringStack.push(currentString);

                number = 0;
                currentString = "";
            }

            else if (ch == ']') {
                int repeat = countStack.pop();
                String previousString = stringStack.pop();

                currentString = previousString + currentString.repeat(repeat);
            }

            else {
                currentString += ch;
            }
        }

        return currentString;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter encoded string: ");
        String s = sc.nextLine();

        String result = decodeString(s);

        System.out.println("Decoded string: " + result);

        sc.close();
    }
}
