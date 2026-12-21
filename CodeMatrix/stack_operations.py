MAX = 3

s = [0] * MAX
top = -1

# Push operation
def push(item):

    global top

    if top == MAX - 1:
        print("\n-----------Stack overflow-----------")
        return

    top = top + 1
    s[top] = item

# Pop operation
def pop():

    global top

    if top == -1:
        print("\n-----------Stack underflow-----------")
        return None

    item = s[top]
    top = top - 1

    return item

# Display operation
def display():

    if top == -1:
        print("\n-----------Stack is empty-----------")
        return

    print("\nStack elements are:")

    for i in range(top, -1, -1):
        print("|", s[i], "|")


# Palindrome operation
def palindrome():

    flag = 1

    if top == -1:
        print("\n-----------Stack is empty-----------")
        return

    print("\nStack content are:")

    for i in range(top, -1, -1):
        print("|", s[i], "|")

    print("\nReverse of stack content are:")

    for i in range(0, top + 1):
        print("|", s[i], "|")

    for i in range(0, top // 2 + 1):

        if s[i] != s[top - i]:
            flag = 0
            break

    if flag == 1:
        print("\nIt is palindrome number")
    else:
        print("\nIt is not a palindrome number")


# Main program
def main():

    while True:

        print("\n\n-----------Menu----------- : ")
        print("=>1.Push an Element to Stack and Overflow demo")
        print("=>2.Pop an Element from Stack and Underflow demo")
        print("=>3.Palindrome demo")
        print("=>4.Display")
        print("=>5.Exit")

        choice = int(input("\nEnter your choice: "))

        if choice == 1:

            item = int(input("\nEnter an element to be pushed: "))
            push(item)

        elif choice == 2:

            item = pop()

            if item is not None:
                print("\nElement popped is:", item)

        elif choice == 3:

            palindrome()

        elif choice == 4:

            display()

        elif choice == 5:

            print("\nExiting program...")
            break

        else:

            print("\nPlease enter valid choice")


if __name__ == "__main__":
    main()
