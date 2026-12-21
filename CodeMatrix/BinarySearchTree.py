class BSTNode:

    def __init__(self, value):

        self.data = value
        self.lchild = None
        self.rchild = None


# Create a new node
def create():

    value = int(input("\nEnter The value: "))

    return BSTNode(value)


# Insert a node into BST
def insert(root, newnode):

    if newnode.data < root.data:

        if root.lchild is None:
            root.lchild = newnode

        else:
            insert(root.lchild, newnode)

    elif newnode.data > root.data:

        if root.rchild is None:
            root.rchild = newnode

        else:
            insert(root.rchild, newnode)


# Search an element in BST
def search(root):

    if root is None:

        print("\nBST is empty.")
        return

    key = int(input("\nEnter Element to be searched: "))

    cur = root

    while cur is not None:

        if cur.data == key:

            print("\nKey element is present in BST")
            return

        if key < cur.data:

            cur = cur.lchild

        else:

            cur = cur.rchild

    print("\nKey element is not found in the BST")


# Inorder traversal
def inorder(root):

    if root is not None:

        inorder(root.lchild)

        print(root.data, end=" ")

        inorder(root.rchild)


# Preorder traversal
def preorder(root):

    if root is not None:

        print(root.data, end=" ")

        preorder(root.lchild)

        preorder(root.rchild)


# Postorder traversal
def postorder(root):

    if root is not None:

        postorder(root.lchild)

        postorder(root.rchild)

        print(root.data, end=" ")


# Main program
def main():

    root = None

    while True:

        print("\n-------BST MENU-------")
        print("1. Create a BST")
        print("2. Search")
        print("3. BST Traversals")
        print("4. Exit")

        ch = int(input("Enter your choice: "))

        if ch == 1:

            n = int(input("\nEnter the number of elements: "))

            for i in range(1, n + 1):

                newnode = create()

                if root is None:

                    root = newnode

                else:

                    insert(root, newnode)

        elif ch == 2:

            search(root)

        elif ch == 3:

            if root is None:

                print("\nTree Is Not Created")

            else:

                print("\nThe Preorder display: ", end="")
                preorder(root)

                print("\nThe Inorder display: ", end="")
                inorder(root)

                print("\nThe Postorder display: ", end="")
                postorder(root)

                print()

        elif ch == 4:

            print("Exiting program...")
            break

        else:

            print("Invalid choice.")


if __name__ == "__main__":
    main()
