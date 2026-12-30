#include <iostream>
#include <vector>
#include <unordered_map>
using namespace std;

string kthDistinct(vector<string>& arr, int k) {

    unordered_map<string, int> freq;

    // Count frequency
    for (string s : arr) {
        freq[s]++;
    }

    // Find kth distinct string
    for (string s : arr) {

        if (freq[s] == 1) {
            k--;

            if (k == 0) {
                return s;
            }
        }
    }

    return "";
}

int main() {

    vector<string> arr = {"d", "b", "c", "b", "c", "a"};

    int k = 2;

    string result = kthDistinct(arr, k);

    cout << "Kth distinct string: \"" << result << "\"" << endl;

    return 0;
}
