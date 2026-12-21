MAX = 5

circular_queue = [''] * MAX
front = -1
rear = -1


def isEmpty():
    if front == -1 and rear == -1:
        return True
    else:
        return False


def isFull():
    if (rear + 1) % MAX == front:
        return True
    else:
        return False


def insertElement(element):
    global front, rear

    if isFull():
        print("Circular Queue Overflow")
        return

    elif isEmpty():
        front = rear = 0

    else:
        rear = (rear + 1) % MAX

    circular_queue[rear] = element


def deleteElement():
    global front, rear

    if isEmpty():
        print("Circular Queue Underflow")
        return

    elif front == rear:
        front = rear = -1

    else:
        front = (front + 1) % MAX


def display():
    if isEmpty():
        print("Circular Queue is empty")
        return

    print("Circular Queue elements: ", end="")

    i = front

    while True:
        print(circular_queue[i], end=" ")
        i = (i + 1) % MAX

        if i == (rear + 1) % MAX:
            break

    print()


def main():
    while True:
        print("\n\n---- Circular Queue Menu ----")
        print("1. Insert an Element")
        print("2. Delete an Element")
        print("3. Display Circular Queue")
        print("4. Exit")

        choice = int(input("Enter your choice: "))

        if choice == 1:
            element = input("Enter element to be inserted: ")
            insertElement(element[0])

        elif choice == 2:
            deleteElement()

        elif choice == 3:
            display()

        elif choice == 4:
            print("Exiting...")
            break

        else:
            print("Invalid choice! Please enter a valid option.")


if __name__ == "__main__":
    main()
