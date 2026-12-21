class Node:
    def __init__(self, usn, name, branch, sem, phone):
        self.usn = usn
        self.name = name
        self.branch = branch
        self.sem = sem
        self.phone = phone
        self.link = None


start = None
count = 0


def create():
    global count

    print("\nEnter the USN, Name, Branch, Sem, PhoneNo of the student:")

    usn = input()
    name = input()
    branch = input()
    sem = int(input())
    phone = int(input())

    snode = Node(usn, name, branch, sem, phone)

    count += 1

    return snode


def insertfront():
    global start

    temp = create()

    if start is None:
        return temp

    temp.link = start

    return temp


def deletefront():
    global start, count

    if start is None:
        print("\nLinked list is empty")
        return None

    temp = start

    print("\nThe Student node with USN:", temp.usn, "is deleted")

    start = start.link
    count -= 1

    return start


def insertend():
    global start

    temp = create()

    if start is None:
        return temp

    cur = start

    while cur.link is not None:
        cur = cur.link

    cur.link = temp

    return start


def deleteend():
    global start, count

    if start is None:
        print("\nLinked List is empty")
        return None

    if start.link is None:
        print("\nThe student node with USN:", start.usn, "is deleted")

        count -= 1

        return None

    prev = None
    cur = start

    while cur.link is not None:
        prev = cur
        cur = cur.link

    print("\nThe student node with USN:", cur.usn, "is deleted")

    prev.link = None
    count -= 1

    return start


def display():
    if start is None:
        print("\nNo Contents to display in SLL")
        print("No of student nodes is 0")
        return

    cur = start
    num = 1

    print("\nThe contents of SLL:")

    while cur is not None:
        print("\n|", num, "| |USN:", cur.usn,
              "| |Name:", cur.name,
              "| |Branch:", cur.branch,
              "| |Sem:", cur.sem,
              "| |Ph:", cur.phone, "|")

        cur = cur.link
        num += 1

    print("\nNo of student nodes is", count)


def stackdemo():
    global start

    while True:
        print("\n--------Stack Demo using SLL--------")
        print("\n1: Push operation")
        print("2: Pop operation")
        print("3: Display")
        print("4: Exit")

        ch = int(input("\nEnter your choice for stack demo: "))

        if ch == 1:
            start = insertfront()

        elif ch == 2:
            start = deletefront()

        elif ch == 3:
            display()

        else:
            return


def main():
    global start

    while True:
        print("\n--------Menu--------")
        print("Enter your choice for SLL operation")
        print("\n1: Create SLL of Student Nodes")
        print("2: Display Status")
        print("3: Insert At End")
        print("4: Delete At End")
        print("5: Stack Demo using SLL")
        print("6: Exit")

        ch = int(input("\nEnter your choice: "))

        if ch == 1:
            n = int(input("\nEnter the no of students: "))

            for i in range(1, n + 1):
                start = insertfront()

        elif ch == 2:
            display()

        elif ch == 3:
            start = insertend()

        elif ch == 4:
            start = deleteend()

        elif ch == 5:
            stackdemo()

        elif ch == 6:
            print("Exiting...")
            break

        else:
            print("\nPlease enter the valid choice")


if __name__ == "__main__":
    main()
