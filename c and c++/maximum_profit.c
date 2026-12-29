#include <stdio.h>
#include <stdlib.h>

long long maxProfit(int n, int edges[][2],
                    int edgeCount, int score[]) {

    // Step 1: Store dependencies
    int pre[22] = {0};

    for (int i = 0; i < edgeCount; i++) {

        int u = edges[i][0];
        int v = edges[i][1];

        pre[v] |= (1 << u);
    }

    // Step 2: Create DP array
    int total = 1 << n;

    long long *dp =
        (long long *)malloc(total * sizeof(long long));

    for (int i = 0; i < total; i++) {
        dp[i] = -1;
    }

    dp[0] = 0;

    // Step 3: Process all possible masks
    for (int mask = 0; mask < total; mask++) {

        if (dp[mask] == -1)
            continue;

        // Count processed nodes
        int position = 1;

        for (int j = 0; j < n; j++) {
            if (mask & (1 << j)) {
                position++;
            }
        }

        // Step 4: Select the next node
        for (int i = 0; i < n; i++) {

            // Skip already processed nodes
            if (mask & (1 << i))
                continue;

            // Check dependencies
            if ((pre[i] & mask) != pre[i])
                continue;

            // Create new mask
            int newMask = mask | (1 << i);

            long long profit =
                dp[mask] + (long long)score[i] * position;

            if (profit > dp[newMask]) {
                dp[newMask] = profit;
            }
        }
    }

    long long answer = dp[total - 1];

    free(dp);

    return answer;
}

int main() {

    int n = 3;

    int edges[][2] = {
        {0, 1},
        {0, 2}
    };

    int edgeCount = 2;

    int score[] = {1, 6, 3};

    printf("Maximum Profit: %lld\n",
           maxProfit(n, edges, edgeCount, score));

    return 0;
}
