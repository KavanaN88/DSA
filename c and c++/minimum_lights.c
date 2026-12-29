#include <stdio.h>
#include <stdlib.h>

int minLights(int lights[], int n) {
    int *diff = (int *)calloc(n + 1, sizeof(int));
    int *covered = (int *)calloc(n, sizeof(int));

    // Step 1: Mark the positions covered by existing lights
    for (int i = 0; i < n; i++) {
        if (lights[i] > 0) {
            int left = i - lights[i];
            int right = i + lights[i];

            if (left < 0)
                left = 0;

            if (right >= n)
                right = n - 1;

            diff[left]++;
            diff[right + 1]--;
        }
    }

    // Step 2: Find which positions are already covered
    int active = 0;

    for (int i = 0; i < n; i++) {
        active += diff[i];

        if (active > 0)
            covered[i] = 1;
    }

    // Step 3: Add new lights wherever necessary
    int count = 0;

    for (int i = 0; i < n; i++) {
        if (covered[i] == 0) {

            int position = i + 1;

            if (position >= n)
                position = n - 1;

            int left = position - 1;
            int right = position + 1;

            if (left < 0)
                left = 0;

            if (right >= n)
                right = n - 1;

            for (int j = left; j <= right; j++) {
                covered[j] = 1;
            }

            count++;
        }
    }

    free(diff);
    free(covered);

    return count;
}

int main() {
    int n;

    printf("Enter number of positions: ");
    scanf("%d", &n);

    int lights[n];

    printf("Enter light values: ");
    for (int i = 0; i < n; i++) {
        scanf("%d", &lights[i]);
    }

    int result = minLights(lights, n);

    printf("Minimum new lights required: %d\n", result);

    return 0;
}
