def tower(n, source, temp, destination):

    if n == 0:
        return

    tower(n - 1, source, destination, temp)

    print("\nMove disc", n, "from", source, "to", destination)

    tower(n - 1, temp, source, destination)


# Main program

n = int(input("Enter the number of discs: "))

tower(n, 'A', 'B', 'C')

total_moves = (2 ** n) - 1

print("\nTotal Number of moves are:", total_moves)
