#include <stdio.h>
int flipLights(int n, int presses) {
    if(presses == 0)
        return 1;

    if(n == 1) 
        return 2;

    if(n == 2) 
        return (presses == 1) ? 3 : 4;

    if (presses == 1)
        return 4;
    
    if (presses == 2)
        return 7;

    return 2;
}

int main() {
    int n, presses;

    printf("Enter the number of bulbs : ");
    scanf("%d", &n);

    printf("Enter the number of button presses : ");
    scanf("%d", &presses);

    int result = flipLights(n, presses);

    printf("Number of possible states : %d\n", result);

    return 0;
}
