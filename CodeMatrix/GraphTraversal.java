package CodeMatrix;
import java.util.Scanner;

public class GraphTraversal {

    static int a[][] = new int[50][50];
    static int visited[] = new int[50];
    static int n;

    static int q[] = new int[50];
    static int front = -1, rear = -1;

    static void bfs(int v) {
        int i, cur;

        visited[v] = 1;
        q[++rear] = v;

        while (front != rear) {
            cur = q[++front];

            for (i = 1; i <= n; i++) {
                if (a[cur][i] == 1 && visited[i] == 0) {
                    q[++rear] = i;
                    visited[i] = 1;
                    System.out.print(i + " ");
                }
            }
        }
    }

    static void dfs(int v) {
        int i;

        visited[v] = 1;

        for (i = 1; i <= n; i++) {
            if (a[v][i] == 1 && visited[i] == 0) {
                System.out.print(i + " ");
                dfs(i);
            }
        }
    }

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int ch, start, i, j;

        System.out.print("\nEnter the number of vertices in graph: ");
        n = sc.nextInt();

        System.out.println("\nEnter the adjacency matrix:");

        for (i = 1; i <= n; i++) {
            for (j = 1; j <= n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.print("\nEnter the starting vertex: ");
        start = sc.nextInt();

        System.out.println("\n==>1. BFS: Print all nodes reachable from a given starting node");
        System.out.println("==>2. DFS: Print all nodes reachable from a given starting node");
        System.out.println("==>3. Exit");

        System.out.print("\nEnter your choice: ");
        ch = sc.nextInt();

        switch (ch) {

            case 1:
                System.out.print("\nNodes reachable from starting vertex " + start + " are: ");

                bfs(start);

                for (i = 1; i <= n; i++) {
                    if (visited[i] == 0) {
                        System.out.println("\nThe vertex that is not reachable is " + i);
                    }
                }
                break;

            case 2:
                System.out.print("\nNodes reachable from starting vertex " + start + " are: ");

                dfs(start);
                break;

            case 3:
                System.exit(0);

            default:
                System.out.println("\nPlease enter valid choice:");
        }

        sc.close();
    }
}
