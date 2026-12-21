a = [[0 for i in range(50)] for j in range(50)]
visited = [0] * 50
n = 0

q = [0] * 50
front = -1
rear = -1


def bfs(v):
    global front, rear

    visited[v] = 1
    rear += 1
    q[rear] = v

    while front != rear:
        front += 1
        cur = q[front]

        for i in range(1, n + 1):
            if a[cur][i] == 1 and visited[i] == 0:
                rear += 1
                q[rear] = i
                visited[i] = 1
                print(i, end=" ")


def dfs(v):
    visited[v] = 1

    for i in range(1, n + 1):
        if a[v][i] == 1 and visited[i] == 0:
            print(i, end=" ")
            dfs(i)


def main():
    global n

    print("\nEnter the number of vertices in graph:", end=" ")
    n = int(input())

    print("\nEnter the adjacency matrix:")

    for i in range(1, n + 1):
        row = list(map(int, input().split()))

        for j in range(1, n + 1):
            a[i][j] = row[j - 1]

    print("\nEnter the starting vertex:", end=" ")
    start = int(input())

    print("\n==>1. BFS: Print all nodes reachable from a given starting node")
    print("==>2. DFS: Print all nodes reachable from a given starting node")
    print("==>3. Exit")

    ch = int(input("\nEnter your choice: "))

    if ch == 1:
        print("\nNodes reachable from starting vertex", start, "are:", end=" ")

        bfs(start)

        for i in range(1, n + 1):
            if visited[i] == 0:
                print("\nThe vertex that is not reachable is", i)

    elif ch == 2:
        print("\nNodes reachable from starting vertex", start, "are:", end=" ")

        dfs(start)

    elif ch == 3:
        exit()

    else:
        print("\nPlease enter valid choice:")


if __name__ == "__main__":
    main()
