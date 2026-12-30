#include <iostream>
#include <vector>
using namespace std;

class Solution {

public:

    vector<int> productExceptSelf(vector<int>& nums) {

        int n = nums.size();

        vector<int> answer(n, 1);

        int prefix = 1;

        // Calculate left products
        for (int i = 0; i < n; i++) {

            answer[i] = prefix;

            prefix = prefix * nums[i];
        }

        int suffix = 1;

        // Calculate right products
        for (int i = n - 1; i >= 0; i--) {

            answer[i] = answer[i] * suffix;

            suffix = suffix * nums[i];
        }

        return answer;
    }
};

int main() {

    Solution obj;

    vector<int> nums = {1, 2, 3, 4};

    vector<int> result = obj.productExceptSelf(nums);

    cout << "Output: ";

    for (int x : result) {
        cout << x << " ";
    }

    cout << endl;

    return 0;
}
