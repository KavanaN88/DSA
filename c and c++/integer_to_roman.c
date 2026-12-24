#include <stdio.h>

void intToRoman(int num) {

    int values[] = {
        1000, 900, 500, 400, 
        100, 90, 50, 40, 
        10, 9, 5, 4, 1
    };

    char *symbols[] = {
        "M", "CM", "D", "CD", 
        "C", "XC", "L", "XL",
        "X", "IX", "V", "IV", "I"
    };

    printf("Roman numeral: ");
        for(int i=0; i<13; i++) {
            while(num >= values[i]) {
                printf("%s", symbols[i]);
                num = num - values[i];
            }
        }
        printf("\n");
    }

int main() {
    int num;
    printf("Enter an integer : ");
    scanf("%d", &num);
    intToRoman(num);
    return 0;
}