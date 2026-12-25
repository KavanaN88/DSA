#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define MAX_WORDS 5000
#define MAX_LEN 10005
#define WORD_LEN 31

int main() {
    char s[MAX_LEN];
    char words[MAX_WORDS][WORD_LEN];

    int n;

    printf("Enter the string: ");
    scanf("%10000s", s);

    printf("Enter number of words: ");
    scanf("%d", &n);

    printf("Enter the words:\n");

    for (int i = 0; i < n; i++) {
        scanf("%30s", words[i]);
    }

    int strLen = strlen(s);
    int wordLen = strlen(words[0]);
    int totalLen = n * wordLen;

    int *result = malloc((strLen + 1) * sizeof(int));
    int *required = calloc(n, sizeof(int));
    int *used = calloc(n, sizeof(int));

    int resultSize = 0;

    // Count the required frequency of each distinct word
    for (int i = 0; i < n; i++) {
        int first = 1;

        for (int j = 0; j < i; j++) {
            if (strcmp(words[i], words[j]) == 0) {
                first = 0;
                break;
            }
        }

        if (first) {
            for (int j = 0; j < n; j++) {
                if (strcmp(words[i], words[j]) == 0) {
                    required[i]++;
                }
            }
        }
    }

    // Check every possible starting position
    for (int i = 0; i + totalLen <= strLen; i++) {

        for (int j = 0; j < n; j++) {
            used[j] = 0;
        }

        int count = 0;

        for (int j = 0; j < n; j++) {
            char *current = s + i + j * wordLen;
            int found = -1;

            // Find the matching word
            for (int k = 0; k < n; k++) {
                if (required[k] > 0 &&
                    strncmp(current, words[k], wordLen) == 0) {
                    found = k;
                    break;
                }
            }

            if (found == -1 || used[found] >= required[found]) {
                break;
            }

            used[found]++;
            count++;
        }

        if (count == n) {
            result[resultSize++] = i;
        }
    }

    printf("Starting indices: [");

    for (int i = 0; i < resultSize; i++) {
        printf("%d", result[i]);

        if (i < resultSize - 1) {
            printf(", ");
        }
    }

    printf("]\n");

    free(result);
    free(required);
    free(used);

    return 0;
}
