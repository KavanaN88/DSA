#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

long long maxProfit(int n, vector<vector<int>>& edges,
                    vector<int>& score) {

    // Step 1: Store dependencies
    vector<int> pre(n, 0);

    for (auto& edge : edges) {
        int u = edge[0];
        int v = edge[1];

        pre[v] |= (1 << u);
    }

    // Step 2: Create DP array
    int total = 1 << n;

    vector<long long> dp(total, -1);

    dp[0] = 0;

    // Step 3: Process all possible masks
    for (int mask = 0; mask < total; mask++) {

        if (dp[mask] == -1)
            continue;

        // Number of nodes already processed
        int position = __builtin_popcount((unsigned int)mask) + 1;

        // Step 4: Try selecting the next node
        for (int i = 0; i < n; i++) {

            // Check whether node i is already processed
            if (mask & (1 << i))
                continue;

            // Check whether all dependencies are processed
            if ((pre[i] & mask) != pre[i])
                continue;

            // Add the selected node
            int newMask = mask | (1 << i);

            long long profit =
                dp[mask] + (long long)score[i] * position;

            dp[newMask] = max(dp[newMask], profit);
        }
    }

    // Step 5: Return maximum profit
    return dp[total - 1];
}

int main() {

    int n = 3;

    vector<vector<int>> edges = {
        {0, 1},
        {0, 2}
    };

    vector<int> score = {1, 6, 3};

    cout << "Maximum Profit: "
         << maxProfit(n, edges, score) << endl;

    return 0;
}
