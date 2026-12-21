class Node:

    def __init__(self):
        self.coef = 0
        self.xexp = 0
        self.yexp = 0
        self.zexp = 0
        self.link = None


# Create a new node
def getnode():
    return Node()


# Create header node
def createHeader():
    head = getnode()
    head.link = head
    return head


# Attach a node at the end
def attach(coef, xexp, yexp, zexp, head):

    temp = getnode()

    temp.coef = coef
    temp.xexp = xexp
    temp.yexp = yexp
    temp.zexp = zexp

    cur = head.link

    while cur.link != head:
        cur = cur.link

    cur.link = temp
    temp.link = head

    return head


# Read polynomial
def read_poly(head):

    n = int(input("\nEnter the no of terms in the polynomial: "))

    for i in range(1, n + 1):

        print("\nEnter the", i, "term:")

        coef = int(input("\tCoef = "))

        print("\tEnter Pow(x) Pow(y) and Pow(z):")

        xexp, yexp, zexp = map(int, input().split())

        head = attach(coef, xexp, yexp, zexp, head)

    return head


# Display polynomial
def display(head):

    if head.link == head:
        print("\nPolynomial does not exist.")
        return

    temp = head.link

    while temp != head:

        print(
            f"{temp.coef}x^{temp.xexp}y^{temp.yexp}z^{temp.zexp}",
            end=""
        )

        temp = temp.link

        if temp != head:
            print(" + ", end="")

    print()


# Evaluate polynomial
def poly_evaluate(head):

    x, y, z = map(
        int,
        input("\nEnter the value of x, y and z: ").split()
    )

    total = 0
    poly = head.link

    while poly != head:

        total += (
            poly.coef
            * (x ** poly.xexp)
            * (y ** poly.yexp)
            * (z ** poly.zexp)
        )

        poly = poly.link

    return total


# Compare two polynomial terms
def compare(a, b):

    if a.xexp > b.xexp:
        return 1

    elif a.xexp < b.xexp:
        return -1

    elif a.yexp > b.yexp:
        return 1

    elif a.yexp < b.yexp:
        return -1

    elif a.zexp > b.zexp:
        return 1

    elif a.zexp < b.zexp:
        return -1

    return 0


# Add two polynomials
def poly_sum(head1, head2, head3):

    a = head1.link
    b = head2.link

    while a != head1 and b != head2:

        cmp = compare(a, b)

        if cmp == 0:

            coef = a.coef + b.coef

            if coef != 0:
                head3 = attach(
                    coef, a.xexp, a.yexp, a.zexp, head3
                )

            a = a.link
            b = b.link

        elif cmp > 0:

            head3 = attach(
                a.coef, a.xexp, a.yexp, a.zexp, head3
            )

            a = a.link

        else:

            head3 = attach(
                b.coef, b.xexp, b.yexp, b.zexp, head3
            )

            b = b.link

    # Copy remaining terms of POLY1
    while a != head1:

        head3 = attach(
            a.coef, a.xexp, a.yexp, a.zexp, head3
        )

        a = a.link

    # Copy remaining terms of POLY2
    while b != head2:

        head3 = attach(
            b.coef, b.xexp, b.yexp, b.zexp, head3
        )

        b = b.link

    return head3


# Main program
def main():

    while True:

        print("\n--------Menu--------")
        print("1. Represent and Evaluate a Polynomial P(x,y,z)")
        print("2. Find the sum of two polynomials POLY1(x,y,z) and POLY2(x,y,z)")
        print("3. Exit")

        ch = int(input("Enter your choice: "))

        if ch == 1:

            print("\n----Polynomial evaluation P(x,y,z)----")

            head = createHeader()

            head = read_poly(head)

            print("\nRepresentation of Polynomial for evaluation:")

            display(head)

            res = poly_evaluate(head)

            print("\nResult of polynomial evaluation is :", res)

        elif ch == 2:

            head1 = createHeader()
            head2 = createHeader()
            head3 = createHeader()

            print("\nEnter the POLY1(x,y,z):")

            head1 = read_poly(head1)

            print("\nPolynomial 1 is:")

            display(head1)

            print("\nEnter the POLY2(x,y,z):")

            head2 = read_poly(head2)

            print("\nPolynomial 2 is:")

            display(head2)

            print("\nPolynomial addition result:")

            head3 = poly_sum(head1, head2, head3)

            display(head3)

        elif ch == 3:

            print("Exiting program...")
            break

        else:

            print("Invalid choice. Please try again.")


if __name__ == "__main__":
    main()
