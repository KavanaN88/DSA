#include <iostream>
#include <cmath>
using namespace std;

class Solution {
public:
    int bulbSwitch(int n) {
        return (int)sqrt(n);
    }
};

int main() {
    int n;

    cout << "Enter number of bulbs: ";
    cin >> n;

    Solution obj;

    cout << "Number of bulbs ON: "
         << obj.bulbSwitch(n) << endl;

    return 0;
}