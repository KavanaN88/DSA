package CodeMatrix;
import java.util.Scanner;

public class HashingLinearProbing {

    static int key[] = new int[20];
    static int n, m;
    static int ht[];
    static int index;
    static int count = 0;

    static void insert(int key) {

        index = key % m;

        while (ht[index] != -1) {
            index = (index + 1) % m;
        }

        ht[index] = key;
        count++;
    }

    static void display() {

        int i;

        if (count == 0) {
            System.out.println("\nHash Table is empty");
            return;
        }

        System.out.println("\nHash Table contents are:");

        for (i = 0; i < m; i++) {
            System.out.println("\n T[" + i + "] --> " + ht[i]);
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int i;

        System.out.print("\nEnter the number of employee records (N): ");
        n = sc.nextInt();

        System.out.print("\nEnter the two digit memory locations (m) for hash table: ");
        m = sc.nextInt();

        ht = new int[m];

        for (i = 0; i < m; i++) {
            ht[i] = -1;
        }

        System.out.println("\nEnter the four digit key values (K) for N Employee Records:");

        for (i = 0; i < n; i++) {
            key[i] = sc.nextInt();
        }

        for (i = 0; i < n; i++) {

            if (count == m) {
                System.out.println("\n-----Hash table is full. Cannot insert the record "
                        + (i + 1) + " key-----");
                break;
            }

            insert(key[i]);
        }

        display();

        sc.close();
    }
}
