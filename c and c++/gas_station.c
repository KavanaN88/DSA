#include <stdio.h>

int canCompleteCircuit(int gas[], int cost[], int n) {

    int total = 0;
    int tank = 0;
    int start = 0;

    for (int i = 0; i < n; i++) {

        int diff = gas[i] - cost[i];

        total += diff;

        tank += diff;

        if (tank < 0) {

            start = i + 1;

            tank = 0;
        }
    }

    if (total < 0) {
        return -1;
    }

    return start;
}

int main() {

    int gas[] = {1, 2, 3, 4, 5};

    int cost[] = {3, 4, 5, 1, 2};

    int n = 5;

    int result = canCompleteCircuit(gas, cost, n);

    printf("Starting station index: %d\n", result);

    return 0;
}
