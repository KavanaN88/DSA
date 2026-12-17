class Day:
    def __init__(self):
        self.dayName = ""
        self.date = 0
        self.activity = ""

# Create a day
def create(day):
    day.dayName = input("Enter the day name: ")
    day.date = int(input("Enter the date: "))
    day.activity = input("Enter the activity for the day: ")

# Read calendar details
def read(calendar, size):
    for i in range(size):
        print(f"Enter details for Day {i + 1}:")
        create(calendar[i])
        print()

# Display weekly activities
def display(calendar, size):
    print("\nWeek's Activity Details:")

    for i in range(size):
        print(f"Day {i + 1}:")
        print("Day Name:", calendar[i].dayName)
        print("Date:", calendar[i].date)
        print("Activity:", calendar[i].activity)
        print()

# Main program
def main():
    size = int(input("Enter the number of days in the week: "))

    calendar = [Day() for _ in range(size)]

    read(calendar, size)
    display(calendar, size)


if __name__ == "__main__":
    main()
