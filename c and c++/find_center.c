#include <stdio.h>
int findCenter(int edges[][2], int n) {
    if (edges[0][0] == edges[1][0] ||
        edges[0][0] == edges[1][1]) {
        return edges[0][0];
    }
    return edges[0][1];
}
int main() {
    int n = 3;
    int edges[3][2] = {
        {1, 2},
        {2, 3},
        {4, 2}
    };
    int result = findCenter(edges, n);
    printf("Center node: %d\n", result);
    return 0;
}
