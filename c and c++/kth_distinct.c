#include <stdio.h>
#include <string.h>

char* kthDistinct(char** arr, int arrSize, int k) {

    int count[1000] = {0};

    // Count frequency
    for (int i = 0; i < arrSize; i++) {
        for (int j = 0; j < arrSize; j++) {
            if (strcmp(arr[i], arr[j]) == 0) {
                count[i]++;
            }
        }
    }

    // Find kth distinct string
    int distinct = 0;

    for (int i = 0; i < arrSize; i++) {

        if (count[i] == 1) {
            distinct++;

            if (distinct == k) {
                return arr[i];
            }
        }
    }

    return "";
}

int main() {

    char* arr[] = {"d", "b", "c", "b", "c", "a"};

    int n = 6;
    int k = 2;

    char* result = kthDistinct(arr, n, k);

    printf("Kth distinct string: \"%s\"\n", result);

    return 0;
}
