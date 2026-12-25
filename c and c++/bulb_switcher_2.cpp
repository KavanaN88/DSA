#include <iostream>
using namespace std;

class Solution {
    public:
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
};

int main() {
    int n, presses;

    cout << "Enter the number of bulbs : ";
    cin >> n;

    cout << "Enter the number of button presses : ";
    cin >> presses;

    Solution obj;
    int result = obj.flipLights(n, presses);

    cout << "Number of possible states : " << result << endl;

    return 0;
}
