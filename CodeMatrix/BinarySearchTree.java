package CodeMatrix;
import java.util.Scanner;

class BSTNode {

    int data;
    BSTNode lchild;
    BSTNode rchild;

    BSTNode(int value) {
        data = value;
        lchild = null;
        rchild = null;
    }
}

public class BinarySearchTree {

    static Scanner sc = new Scanner(System.in);

    // Create a new node
    static BSTNode create() {

        System.out.print("\nEnter The value: ");
        int value = sc.nextInt();

        return new BSTNode(value);
    }

    // Insert a node into BST
    static void insert(BSTNode root, BSTNode newnode) {

        if (newnode.data < root.data) {

            if (root.lchild == null) {
                root.lchild = newnode;
            } else {
                insert(root.lchild, newnode);
            }
        }

        else if (newnode.data > root.data) {

            if (root.rchild == null) {
                root.rchild = newnode;
            } else {
                insert(root.rchild, newnode);
            }
        }
    }

    // Search an element in BST
    static void search(BSTNode root) {

        if (root == null) {
            System.out.println("\nBST is empty.");
            return;
        }

        System.out.print("\nEnter Element to be searched: ");
        int key = sc.nextInt();

        BSTNode cur = root;

        while (cur != null) {

            if (cur.data == key) {
                System.out.println("\nKey element is present in BST");
                return;
            }

            if (key < cur.data) {
                cur = cur.lchild;
            } else {
                cur = cur.rchild;
            }
        }

        System.out.println("\nKey element is not found in the BST");
    }

    // Inorder traversal
    static void inorder(BSTNode root) {

        if (root != null) {

            inorder(root.lchild);

            System.out.print(root.data + " ");

            inorder(root.rchild);
        }
    }

    // Preorder traversal
    static void preorder(BSTNode root) {

        if (root != null) {

            System.out.print(root.data + " ");

            preorder(root.lchild);

            preorder(root.rchild);
        }
    }

    // Postorder traversal
    static void postorder(BSTNode root) {

        if (root != null) {

            postorder(root.lchild);

            postorder(root.rchild);

            System.out.print(root.data + " ");
        }
    }

    // Main method
    public static void main(String[] args) {

        int ch, n, i;

        BSTNode root = null;
        BSTNode newnode;

        while (true) {

            System.out.println("\n-------BST MENU-------");
            System.out.println("1. Create a BST");
            System.out.println("2. Search");
            System.out.println("3. BST Traversals");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch (ch) {

                case 1:

                    System.out.print("\nEnter the number of elements: ");
                    n = sc.nextInt();

                    for (i = 1; i <= n; i++) {

                        newnode = create();

                        if (root == null) {
                            root = newnode;
                        } else {
                            insert(root, newnode);
                        }
                    }

                    break;

                case 2:

                    search(root);

                    break;

                case 3:

                    if (root == null) {

                        System.out.println("\nTree Is Not Created");

                    } else {

                        System.out.print("\nThe Preorder display: ");
                        preorder(root);

                        System.out.print("\nThe Inorder display: ");
                        inorder(root);

                        System.out.print("\nThe Postorder display: ");
                        postorder(root);

                        System.out.println();
                    }

                    break;

                case 4:

                    System.out.println("Exiting program...");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}
