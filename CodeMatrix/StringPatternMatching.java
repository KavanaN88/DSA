package CodeMatrix;
import java.util.Scanner;

public class StringPatternMatching {

    static String str, pat, rep, res;
    static int flag = 0;

    // Function to perform pattern matching
    static void stringmatch() {

        StringBuilder result = new StringBuilder();

        int c = 0;
        int m;
        int i;
        int k;

        while (c < str.length()) {

            m = c;
            i = 0;

            // Check whether pattern matches
            while (m < str.length() &&
                   i < pat.length() &&
                   str.charAt(m) == pat.charAt(i)) {

                m++;
                i++;
            }

            // Pattern found
            if (i == pat.length()) {

                flag = 1;

                // Copy replacement string
                for (k = 0; k < rep.length(); k++) {
                    result.append(rep.charAt(k));
                }

                // Move past matched pattern
                c = m;
            }
            else {

                // Copy original character
                result.append(str.charAt(c));
                c++;
            }
        }

        res = result.toString();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the main string:");
        str = sc.nextLine();

        System.out.print("\nEnter the pat string:");
        pat = sc.nextLine();

        System.out.print("\nEnter the replace string:");
        rep = sc.nextLine();

        System.out.println("\nThe string before pattern match is:");
        System.out.println(str);

        if (pat.length() == 0) {
            System.out.println("Pattern string cannot be empty");
        }
        else {
            stringmatch();

            if (flag == 1) {
                System.out.println(
                    "\nThe string after pattern match and replace is:"
                );
                System.out.println(res);
            }
            else {
                System.out.println("\nPattern string is not found");
            }
        }

        sc.close();
    }
}
