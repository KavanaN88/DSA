#include <stdio.h>
#include <math.h>
int bulbSwitch(int n) {
    return (int)sqrt(n);
}
int main() {
    int n;
    printf("Enter number of bulbs: ");
    scanf("%d", &n);
    int result = bulbSwitch(n);
    printf("Number of bulbs ON: %d\n", result);
    return 0;
}
