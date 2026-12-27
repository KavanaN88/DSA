#include <stdio.h>

int main() {

    int n;

    printf("Enter array size: ");
    scanf("%d", &n);

    int nums[n];

    printf("Enter array elements:\n");

    for (int i = 0; i < n; i++) {
        scanf("%d", &nums[i]);
    }

    // Step 1: Place numbers in correct positions
    for (int i = 0; i < n; i++) {

        while (nums[i] >= 1 &&
               nums[i] <= n &&
               nums[nums[i] - 1] != nums[i]) {

            int temp = nums[i];

            nums[i] = nums[temp - 1];

            nums[temp - 1] = temp;
        }
    }

    // Step 2: Find the first missing positive
    int answer = n + 1;

    for (int i = 0; i < n; i++) {

        if (nums[i] != i + 1) {
            answer = i + 1;
            break;
        }
    }

    // Step 3: Display result
    printf("First Missing Positive: %d\n", answer);

    return 0;
}
