package CodeMatrix;
import java.util.Scanner;

class Node
{
    String usn, name, branch;
    int sem;
    long phone;
    Node link;

    Node(String usn, String name, String branch, int sem, long phone)
    {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.sem = sem;
        this.phone = phone;
        link = null;
    }
}

public class StudentSLL
{
    static Node start = null;
    static int count = 0;

    static Scanner sc = new Scanner(System.in);

    static Node create()
    {
        System.out.println("\nEnter the USN, Name, Branch, Sem, PhoneNo of the student:");

        String usn = sc.next();
        String name = sc.next();
        String branch = sc.next();
        int sem = sc.nextInt();
        long phone = sc.nextLong();

        Node snode = new Node(usn, name, branch, sem, phone);

        count++;

        return snode;
    }

    static Node insertfront()
    {
        Node temp = create();

        if (start == null)
        {
            return temp;
        }

        temp.link = start;

        return temp;
    }

    static Node deletefront()
    {
        if (start == null)
        {
            System.out.println("\nLinked list is empty");
            return null;
        }

        Node temp = start;

        System.out.println("\nThe Student node with USN:" + temp.usn + " is deleted");

        start = start.link;
        count--;

        return start;
    }

    static Node insertend()
    {
        Node temp = create();

        if (start == null)
        {
            return temp;
        }

        Node cur = start;

        while (cur.link != null)
        {
            cur = cur.link;
        }

        cur.link = temp;

        return start;
    }

    static Node deleteend()
    {
        if (start == null)
        {
            System.out.println("\nLinked List is empty");
            return null;
        }

        if (start.link == null)
        {
            System.out.println("\nThe student node with USN:" + start.usn + " is deleted");

            count--;

            return null;
        }

        Node prev = null;
        Node cur = start;

        while (cur.link != null)
        {
            prev = cur;
            cur = cur.link;
        }

        System.out.println("\nThe student node with USN:" + cur.usn + " is deleted");

        prev.link = null;
        count--;

        return start;
    }

    static void display()
    {
        if (start == null)
        {
            System.out.println("\nNo Contents to display in SLL");
            System.out.println("No of student nodes is 0");
            return;
        }

        Node cur = start;
        int num = 1;

        System.out.println("\nThe contents of SLL:");

        while (cur != null)
        {
            System.out.println("\n|" + num + "| |USN:" + cur.usn +
                    "| |Name:" + cur.name +
                    "| |Branch:" + cur.branch +
                    "| |Sem:" + cur.sem +
                    "| |Ph:" + cur.phone + "|");

            cur = cur.link;
            num++;
        }

        System.out.println("\nNo of student nodes is " + count);
    }

    static void stackdemo()
    {
        int ch;

        while (true)
        {
            System.out.println("\n--------Stack Demo using SLL--------");
            System.out.println("\n1: Push operation");
            System.out.println("2: Pop operation");
            System.out.println("3: Display");
            System.out.println("4: Exit");

            System.out.print("\nEnter your choice for stack demo: ");
            ch = sc.nextInt();

            switch (ch)
            {
                case 1:
                    start = insertfront();
                    break;

                case 2:
                    start = deletefront();
                    break;

                case 3:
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
            System.out.println("Enter your choice for SLL operation");
            System.out.println("\n1: Create SLL of Student Nodes");
            System.out.println("2: Display Status");
            System.out.println("3: Insert At End");
            System.out.println("4: Delete At End");
            System.out.println("5: Stack Demo using SLL");
            System.out.println("6: Exit");

            System.out.print("\nEnter your choice: ");
            ch = sc.nextInt();

            switch (ch)
            {
                case 1:
                    System.out.print("\nEnter the no of students: ");
                    n = sc.nextInt();

                    for (i = 1; i <= n; i++)
                    {
                        start = insertfront();
                    }
                    break;

                case 2:
                    display();
                    break;

                case 3:
                    start = insertend();
                    break;

                case 4:
                    start = deleteend();
                    break;

                case 5:
                    stackdemo();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("\nPlease enter the valid choice");
            }
        }
    }
}
