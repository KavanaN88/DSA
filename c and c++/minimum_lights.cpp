#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;

int minLights(vector<int>& lights) {
    int n = lights.size();

    vector<int> diff(n + 1, 0);
    vector<int> covered(n, 0);

    // Step 1: Mark existing light coverage
    for (int i = 0; i < n; i++) {
        if (lights[i] > 0) {
            int left = max(0, i - lights[i]);
            int right = min(n - 1, i + lights[i]);

            diff[left]++;
            diff[right + 1]--;
        }
    }

    // Step 2: Find covered positions
    int active = 0;

    for (int i = 0; i < n; i++) {
        active += diff[i];

        if (active > 0) {
            covered[i] = 1;
        }
    }

    // Step 3: Add new lights
    int count = 0;

    for (int i = 0; i < n; i++) {
        if (covered[i] == 0) {

            int position = min(i + 1, n - 1);

            int left = max(0, position - 1);
            int right = min(n - 1, position + 1);

            for (int j = left; j <= right; j++) {
                covered[j] = 1;
            }

            count++;
        }
    }

    return count;
}

int main() {
    int n;

    cout << "Enter number of positions: ";
    cin >> n;

    vector<int> lights(n);

    cout << "Enter light values: ";
    for (int i = 0; i < n; i++) {
        cin >> lights[i];
    }

    cout << "Minimum new lights required: "
         << minLights(lights) << endl;

    return 0;
}
