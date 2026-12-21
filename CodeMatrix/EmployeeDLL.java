package CodeMatrix;
import java.util.Scanner;

class Node
{
    String ssn, name, dept, designation;
    int sal;
    long phone;

    Node llink, rlink;

    Node(String ssn, String name, String dept,
         String designation, int sal, long phone)
    {
        this.ssn = ssn;
        this.name = name;
        this.dept = dept;
        this.designation = designation;
        this.sal = sal;
        this.phone = phone;

        llink = null;
        rlink = null;
    }
}

public class EmployeeDLL
{
    static Node first = null;
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    static Node create()
    {
        System.out.println("\nEnter the SSN, Name, Department, Designation, Salary, PhoneNo:");

        String ssn = sc.next();
        String name = sc.next();
        String dept = sc.next();
        String designation = sc.next();
        int sal = sc.nextInt();
        long phone = sc.nextLong();

        Node enode = new Node(ssn, name, dept,
                              designation, sal, phone);

        count++;

        return enode;
    }

    static Node insertfront()
    {
        Node temp = create();

        if (first == null)
        {
            return temp;
        }

        temp.rlink = first;
        first.llink = temp;

        return temp;
    }

    static Node insertend()
    {
        Node temp = create();

        if (first == null)
        {
            return temp;
        }

        Node cur = first;

        while (cur.rlink != null)
        {
            cur = cur.rlink;
        }

        cur.rlink = temp;
        temp.llink = cur;

        return first;
    }

    static Node deletefront()
    {
        if (first == null)
        {
            System.out.println("\nDoubly Linked List is empty");
            return null;
        }

        Node temp = first;

        System.out.println("\nThe employee node with SSN:"
                           + temp.ssn + " is deleted");

        first = first.rlink;

        if (first != null)
        {
            first.llink = null;
        }

        count--;

        return first;
    }

    static Node deleteend()
    {
        if (first == null)
        {
            System.out.println("\nDoubly Linked List is empty");
            return null;
        }

        if (first.rlink == null)
        {
            System.out.println("\nThe employee node with SSN:"
                               + first.ssn + " is deleted");

            count--;

            return null;
        }

        Node cur = first;

        while (cur.rlink != null)
        {
            cur = cur.rlink;
        }

        System.out.println("\nThe employee node with SSN:"
                           + cur.ssn + " is deleted");

        cur.llink.rlink = null;

        count--;

        return first;
    }

    static void display()
    {
        Node cur = first;
        int nodeno = 1;

        if (cur == null)
        {
            System.out.println("\nNo Contents to display in DLL");
            System.out.println("No of employee nodes is " + count);
            return;
        }

        while (cur != null)
        {
            System.out.println("\nENode:" + nodeno
                    + "|SSN:" + cur.ssn
                    + "| |Name:" + cur.name
                    + "| |Department:" + cur.dept
                    + "| |Designation:" + cur.designation
                    + "| |Salary:" + cur.sal
                    + "| |Phone no:" + cur.phone + "|");

            cur = cur.rlink;
            nodeno++;
        }

        System.out.println("\nNo of employee nodes is " + count);
    }

    static void deqdemo()
    {
        int ch;

        while (true)
        {
            System.out.println("\nDemo Double Ended Queue Operation");
            System.out.println("1: InsertQueueFront");
            System.out.println("2: DeleteQueueFront");
            System.out.println("3: InsertQueueRear");
            System.out.println("4: DeleteQueueRear");
            System.out.println("5: DisplayStatus");
            System.out.println("6: Exit");

            System.out.print("\nPlease enter your choice: ");
            ch = sc.nextInt();

            switch (ch)
            {
                case 1:
                    first = insertfront();
                    break;

                case 2:
                    first = deletefront();
                    break;

                case 3:
                    first = insertend();
                    break;

                case 4:
                    first = deleteend();
                    break;

                case 5:
                    display();
                    break;

                default:
                    return;
            }
        }
    }

    public static void main(String args[])
    {
        int ch, n, i;

        while (true)
        {
            System.out.println("\n--------Menu--------");
            System.out.println("1: Create DLL of Employee Nodes");
            System.out.println("2: Display Status");
            System.out.println("3: Insert At End");
            System.out.println("4: Delete At End");
            System.out.println("5: Insert At Front");
            System.out.println("6: Delete At Front");
            System.out.println("7: Double Ended Queue Demo using DLL");
            System.out.println("8: Exit");

            System.out.print("\nPlease enter your choice: ");
            ch = sc.nextInt();

            switch (ch)
            {
                case 1:
                    System.out.print("\nEnter the no of Employees: ");
                    n = sc.nextInt();

                    for (i = 1; i <= n; i++)
                    {
                        first = insertend();
                    }
                    break;

                case 2:
                    display();
                    break;

                case 3:
                    first = insertend();
                    break;

                case 4:
                    first = deleteend();
                    break;

                case 5:
                    first = insertfront();
                    break;

                case 6:
                    first = deletefront();
                    break;

                case 7:
                    deqdemo();
                    break;

                case 8:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("\nPlease Enter the valid choice");
            }
        }
    }
}
