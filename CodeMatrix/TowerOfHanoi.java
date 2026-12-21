package CodeMatrix;
import java.util.Scanner;

public class TowerOfHanoi {

    static void tower(int n, char source, char temp, char destination) {

        if (n == 0)
            return;

        tower(n - 1, source, destination, temp);

        System.out.println("\nMove disc " + n + " from "
                + source + " to " + destination);

        tower(n - 1, temp, source, destination);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        System.out.println("Enter the number of discs:");
        n = sc.nextInt();

        tower(n, 'A', 'B', 'C');

        int totalMoves = (int) Math.pow(2, n) - 1;

        System.out.println("\nTotal Number of moves are: " + totalMoves);

        sc.close();
    }
}
