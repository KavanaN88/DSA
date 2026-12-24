#include <iostream>
#include <vector>
#include <string>
using namespace std;

class Solution {
public:
    string intToRoman(int num) {

        int values[] = {
            1000, 900, 500, 400,
            100, 90, 50, 40,
            10, 9, 5, 4, 1
        };

        string symbols[] = {
            "M", "CM", "D", "CD",
            "C", "XC", "L", "XL",
            "X", "IX", "V", "IV", "I"
        };

        string result = "";

        for (int i = 0; i < 13; i++) {

            while (num >= values[i]) {

                result += symbols[i];

                num -= values[i];
            }
        }

        return result;
    }
};

int main() {

    int num;

    cout << "Enter an integer: ";
    cin >> num;

    Solution obj;

    cout << "Roman numeral: "
         << obj.intToRoman(num) << endl;

    return 0;
}
