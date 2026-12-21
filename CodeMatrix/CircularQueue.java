package CodeMatrix;
import java.util.Scanner;

public class CircularQueue
{
    static final int MAX = 5;

    static char circular_queue[] = new char[MAX];
    static int front = -1, rear = -1;

    static boolean isEmpty()
    {
        if (front == -1 && rear == -1)
            return true;
        else
            return false;
    }

    static boolean isFull()
    {
        if ((rear + 1) % MAX == front)
            return true;
        else
            return false;
    }

    static void insertElement(char element)
    {
        if (isFull())
        {
            System.out.println("Circular Queue Overflow");
            return;
        }
        else if (isEmpty())
        {
            front = rear = 0;
        }
        else
        {
            rear = (rear + 1) % MAX;
        }

        circular_queue[rear] = element;
    }

    static void deleteElement()
    {
        if (isEmpty())
        {
            System.out.println("Circular Queue Underflow");
            return;
        }
        else if (front == rear)
        {
            front = rear = -1;
        }
        else
        {
            front = (front + 1) % MAX;
        }
    }

    static void display()
    {
        int i;

        if (isEmpty())
        {
            System.out.println("Circular Queue is empty");
            return;
        }

        System.out.print("Circular Queue elements: ");

        i = front;

        do
        {
            System.out.print(circular_queue[i] + " ");
            i = (i + 1) % MAX;
        }
        while (i != (rear + 1) % MAX);

        System.out.println();
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int choice;
        char element;

        do
        {
            System.out.println("\n\n---- Circular Queue Menu ----");
            System.out.println("1. Insert an Element");
            System.out.println("2. Delete an Element");
            System.out.println("3. Display Circular Queue");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter element to be inserted: ");
                    element = sc.next().charAt(0);
                    insertElement(element);
                    break;

                case 2:
                    deleteElement();
                    break;

                case 3:
                    display();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter a valid option.");
            }

        }
        while (choice != 4);

        sc.close();
    }
}
