#include <stdio.h>

void productExceptSelf(int nums[], int n, int answer[]) {

    int prefix = 1;

    // Calculate left products
    for (int i = 0; i < n; i++) {

        answer[i] = prefix;

        prefix = prefix * nums[i];
    }

    int suffix = 1;

    // Calculate right products
    for (int i = n - 1; i >= 0; i--) {

        answer[i] = answer[i] * suffix;

        suffix = suffix * nums[i];
    }
}

int main() {

    int nums[] = {1, 2, 3, 4};

    int n = sizeof(nums) / sizeof(nums[0]);

    int answer[4];

    productExceptSelf(nums, n, answer);

    printf("Output: ");

    for (int i = 0; i < n; i++) {
        printf("%d ", answer[i]);
    }

    printf("\n");

    return 0;
}
