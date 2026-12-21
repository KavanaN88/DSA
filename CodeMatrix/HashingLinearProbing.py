key = [0] * 20
count = 0


def insert(k):
    global count

    index = k % m

    while ht[index] != -1:
        index = (index + 1) % m

    ht[index] = k
    count += 1


def display():

    if count == 0:
        print("\nHash Table is empty")
        return

    print("\nHash Table contents are:")

    for i in range(m):
        print("\n T[{}] --> {}".format(i, ht[i]))


n = int(input("\nEnter the number of employee records (N): "))

m = int(input("\nEnter the two digit memory locations (m) for hash table: "))

ht = [-1] * m

print("\nEnter the four digit key values (K) for N Employee Records:")

for i in range(n):
    key[i] = int(input())

for i in range(n):

    if count == m:
        print("\n-----Hash table is full. Cannot insert the record {} key-----".format(i + 1))
        break

    insert(key[i])

display()
