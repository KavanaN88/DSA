
class Node:
    def __init__(self, ssn, name, dept, designation, sal, phone):
        self.ssn = ssn
        self.name = name
        self.dept = dept
        self.designation = designation
        self.sal = sal
        self.phone = phone

        self.llink = None
        self.rlink = None


first = None
count = 0


def create():
    global count

    print("\nEnter the SSN, Name, Department, Designation, Salary, PhoneNo:")

    ssn = input()
    name = input()
    dept = input()
    designation = input()
    sal = int(input())
    phone = int(input())

    enode = Node(ssn, name, dept, designation, sal, phone)

    count += 1

    return enode


def insertfront():
    global first

    temp = create()

    if first is None:
        return temp

    temp.rlink = first
    first.llink = temp

    return temp


def insertend():
    global first

    temp = create()

    if first is None:
        return temp

    cur = first

    while cur.rlink is not None:
        cur = cur.rlink

    cur.rlink = temp
    temp.llink = cur

    return first


def deletefront():
    global first, count

    if first is None:
        print("\nDoubly Linked List is empty")
        return None

    temp = first

    print("\nThe employee node with SSN:",
          temp.ssn, "is deleted")

    first = first.rlink

    if first is not None:
        first.llink = None

    count -= 1

    return first


def deleteend():
    global first, count

    if first is None:
        print("\nDoubly Linked List is empty")
        return None

    if first.rlink is None:
        print("\nThe employee node with SSN:",
              first.ssn, "is deleted")

        count -= 1

        return None

    cur = first

    while cur.rlink is not None:
        cur = cur.rlink

    print("\nThe employee node with SSN:",
          cur.ssn, "is deleted")

    cur.llink.rlink = None

    count -= 1

    return first


def display():
    cur = first
    nodeno = 1

    if cur is None:
        print("\nNo Contents to display in DLL")
        print("No of employee nodes is", count)
        return

    while cur is not None:
        print("\nENode:", nodeno,
              "|SSN:", cur.ssn,
              "|Name:", cur.name,
              "|Department:", cur.dept,
              "|Designation:", cur.designation,
              "|Salary:", cur.sal,
              "|Phone no:", cur.phone)

        cur = cur.rlink
        nodeno += 1

    print("\nNo of employee nodes is", count)


def deqdemo():
    global first

    while True:
        print("\nDemo Double Ended Queue Operation")
        print("1: InsertQueueFront")
        print("2: DeleteQueueFront")
        print("3: InsertQueueRear")
        print("4: DeleteQueueRear")
        print("5: DisplayStatus")
        print("6: Exit")

        ch = int(input("\nPlease enter your choice: "))

        if ch == 1:
            first = insertfront()

        elif ch == 2:
            first = deletefront()

        elif ch == 3:
            first = insertend()

        elif ch == 4:
            first = deleteend()

        elif ch == 5:
            display()

        else:
            return


def main():
    global first

    while True:
        print("\n--------Menu--------")
        print("1: Create DLL of Employee Nodes")
        print("2: Display Status")
        print("3: Insert At End")
        print("4: Delete At End")
        print("5: Insert At Front")
        print("6: Delete At Front")
        print("7: Double Ended Queue Demo using DLL")
        print("8: Exit")

        ch = int(input("\nPlease enter your choice: "))

        if ch == 1:
            n = int(input("\nEnter the no of Employees: "))

            for i in range(1, n + 1):
                first = insertend()

        elif ch == 2:
            display()

        elif ch == 3:
            first = insertend()

        elif ch == 4:
            first = deleteend()

        elif ch == 5:
            first = insertfront()

        elif ch == 6:
            first = deletefront()

        elif ch == 7:
            deqdemo()

        elif ch == 8:
            print("Exiting...")
            break

        else:
            print("\nPlease Enter the valid choice")


if __name__ == "__main__":
    main()
