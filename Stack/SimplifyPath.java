package Stack;
import java.util.*;

public class SimplifyPath {

    public static String simplifyPath(String path) {

        Stack<String> stack = new Stack<>();

        // Split using one or more slashes
        String[] folders = path.split("/+");

        for (String folder : folders) {

            if (folder.equals("") || folder.equals(".")) {
                continue;
            }

            else if (folder.equals("..")) {

                if (!stack.isEmpty()) {
                    stack.pop();
                }

            }

            else {
                stack.push(folder);
            }
        }

        // Build simplified path
        return "/" + String.join("/", stack);
    }

    public static void main(String[] args) {

        String path = "/home/user/Documents/../Pictures";

        String result = simplifyPath(path);

        System.out.println("Original Path: " + path);
        System.out.println("Simplified Path: " + result);
    }
}
