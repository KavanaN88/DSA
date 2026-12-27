#include <iostream>
#include <string>
using namespace std;

int main() {

    int timer;

    cout << "Enter timer: ";
    cin >> timer;

    if (timer == 0) {
        cout << "Green" << endl;
    }
    else if (timer == 30) {
        cout << "Orange" << endl;
    }
    else if (timer > 30 && timer <= 90) {
        cout << "Red" << endl;
    }
    else {
        cout << "Invalid" << endl;
    }

    return 0;
}
