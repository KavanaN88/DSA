package CodeMatrix;
import java.util.Scanner;

class Day {
    String dayName;
    int date;
    String activity;
}

public class CalendarProgram {

    static Scanner sc = new Scanner(System.in);

    // Function to create and read one day's details
    static void create(Day day) {

        System.out.print("Enter the day name: ");
        day.dayName = sc.nextLine().trim();

        System.out.print("Enter the date: ");
        day.date = Integer.parseInt(sc.nextLine().trim());

        System.out.print("Enter the activity for the day: ");
        day.activity = sc.nextLine().trim();
    }

    // Function to read all calendar details
    static void read(Day[] calendar, int size) {

        for (int i = 0; i < size; i++) {

            System.out.println("Enter details for Day " + (i + 1) + ":");

            create(calendar[i]);

            System.out.println();
        }
    }

    // Function to display weekly activity report
    static void display(Day[] calendar, int size) {

        System.out.println("\nWeek's Activity Details:");

        for (int i = 0; i < size; i++) {

            System.out.println("Day " + (i + 1) + ":");
            System.out.println("Day Name: " + calendar[i].dayName);
            System.out.println("Date: " + calendar[i].date);
            System.out.println("Activity: " + calendar[i].activity);
            System.out.println();
        }
    }

    public static void main(String[] args) {

        System.out.print("Enter the number of days in the week: ");

        int size = Integer.parseInt(sc.nextLine().trim());

        if (size != 7) {
            System.out.println("Please enter exactly 7 days.");
            sc.close();
            return;
        }

        // Dynamically create calendar array
        Day[] calendar = new Day[size];

        for (int i = 0; i < size; i++) {
            calendar[i] = new Day();
        }

        read(calendar, size);

        display(calendar, size);

        sc.close();
    }
}
