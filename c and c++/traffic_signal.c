#include <stdio.h>

int main() {

    int timer;

    printf("Enter timer: ");
    scanf("%d", &timer);

    if (timer == 0) {
        printf("Green\n");
    }
    else if (timer == 30) {
        printf("Orange\n");
    }
    else if (timer > 30 && timer <= 90) {
        printf("Red\n");
    }
    else {
        printf("Invalid\n");
    }

    return 0;
}
