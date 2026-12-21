
package CodeMatrix;

import java.util.Scanner;

class PolyNode {
    int coef;
    int xexp, yexp, zexp;
    PolyNode link;

    PolyNode() {
        coef = 0;
        xexp = 0;
        yexp = 0;
        zexp = 0;
        link = null;
    }
}

public class PolynomialSCLL {

    static Scanner sc = new Scanner(System.in);

    // Create a new node
    static PolyNode getnode() {
        return new PolyNode();
    }

    // Create an empty header node
    static PolyNode createHeader() {
        PolyNode head = getnode();
        head.link = head;
        return head;
    }

    // Attach a new node at the end
    static PolyNode attach(int coef, int xexp, int yexp,
                           int zexp, PolyNode head) {

        PolyNode temp = getnode();

        temp.coef = coef;
        temp.xexp = xexp;
        temp.yexp = yexp;
        temp.zexp = zexp;

        PolyNode cur = head.link;

        while (cur.link != head) {
            cur = cur.link;
        }

        cur.link = temp;
        temp.link = head;

        return head;
    }

    // Read polynomial terms
    static PolyNode read_poly(PolyNode head) {

        System.out.print("\nEnter the no of terms in the polynomial: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.println("\nEnter the " + i + " term:");

            System.out.print("\tCoef = ");
            int coef = sc.nextInt();

            System.out.print("\tEnter Pow(x) Pow(y) and Pow(z): ");

            int xexp = sc.nextInt();
            int yexp = sc.nextInt();
            int zexp = sc.nextInt();

            head = attach(coef, xexp, yexp, zexp, head);
        }

        return head;
    }

    // Display polynomial
    static void display(PolyNode head) {

        if (head.link == head) {
            System.out.println("Polynomial does not exist.");
            return;
        }

        PolyNode temp = head.link;

        while (temp != head) {

            System.out.print(temp.coef + "x^" + temp.xexp
                    + "y^" + temp.yexp + "z^" + temp.zexp);

            temp = temp.link;

            if (temp != head) {
                System.out.print(" + ");
            }
        }

        System.out.println();
    }

    // Evaluate polynomial
    static long poly_evaluate(PolyNode head) {

        System.out.print("\nEnter the value of x, y and z: ");

        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();

        long sum = 0;

        PolyNode poly = head.link;

        while (poly != head) {

            sum += (long) (poly.coef
                    * Math.pow(x, poly.xexp)
                    * Math.pow(y, poly.yexp)
                    * Math.pow(z, poly.zexp));

            poly = poly.link;
        }

        return sum;
    }

    // Compare polynomial terms
    static int compare(PolyNode a, PolyNode b) {

        if (a.xexp != b.xexp) {
            return Integer.compare(a.xexp, b.xexp);
        }

        if (a.yexp != b.yexp) {
            return Integer.compare(a.yexp, b.yexp);
        }

        return Integer.compare(a.zexp, b.zexp);
    }

    // Add two polynomials
    static PolyNode poly_sum(PolyNode head1,
                             PolyNode head2,
                             PolyNode head3) {

        PolyNode a = head1.link;
        PolyNode b = head2.link;

        while (a != head1 && b != head2) {

            int cmp = compare(a, b);

            if (cmp == 0) {

                int coef = a.coef + b.coef;

                if (coef != 0) {
                    head3 = attach(coef, a.xexp,
                            a.yexp, a.zexp, head3);
                }

                a = a.link;
                b = b.link;
            }

            else if (cmp > 0) {

                head3 = attach(a.coef, a.xexp,
                        a.yexp, a.zexp, head3);

                a = a.link;
            }

            else {

                head3 = attach(b.coef, b.xexp,
                        b.yexp, b.zexp, head3);

                b = b.link;
            }
        }

        // Copy remaining terms of polynomial 1
        while (a != head1) {

            head3 = attach(a.coef, a.xexp,
                    a.yexp, a.zexp, head3);

            a = a.link;
        }

        // Copy remaining terms of polynomial 2
        while (b != head2) {

            head3 = attach(b.coef, b.xexp,
                    b.yexp, b.zexp, head3);

            b = b.link;
        }

        return head3;
    }

    // Main method
    public static void main(String[] args) {

        PolyNode head;
        PolyNode head1;
        PolyNode head2;
        PolyNode head3;

        int ch;
        long res;

        while (true) {

            System.out.println("\n--------Menu--------");
            System.out.println("1. Represent and Evaluate a Polynomial P(x,y,z)");
            System.out.println("2. Find the sum of two polynomials POLY1(x,y,z) and POLY2(x,y,z)");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch (ch) {

                case 1:

                    System.out.println(
                            "\n----Polynomial evaluation P(x,y,z)----");

                    head = createHeader();

                    head = read_poly(head);

                    System.out.println(
                            "\nRepresentation of Polynomial for evaluation:");

                    display(head);

                    res = poly_evaluate(head);

                    System.out.println(
                            "Result of polynomial evaluation is : " + res);

                    break;

                case 2:

                    head1 = createHeader();
                    head2 = createHeader();
                    head3 = createHeader();

                    System.out.println("\nEnter the POLY1(x,y,z):");

                    head1 = read_poly(head1);

                    System.out.println("\nPolynomial 1 is:");

                    display(head1);

                    System.out.println("\nEnter the POLY2(x,y,z):");

                    head2 = read_poly(head2);

                    System.out.println("\nPolynomial 2 is:");

                    display(head2);

                    System.out.println("\nPolynomial addition result:");

                    head3 = poly_sum(head1, head2, head3);

                    display(head3);

                    break;

                case 3:

                    System.out.println("Exiting program...");
                    sc.close();
                    System.exit(0);
                    break;

                default:

                    System.out.println("Invalid choice.");
            }
        }
    }
}
