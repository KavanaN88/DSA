#include <iostream>
#include <vector>
#include <unordered_map>
#include <random>
using namespace std;

class RandomizedSet {
private:
    vector<int> nums;
    unordered_map<int, int> mp;
    mt19937 rng;

public:
    RandomizedSet() {
        rng.seed(random_device{}());
    }

    // Insert value
    bool insert(int val) {
        if (mp.find(val) != mp.end()) {
            return false;
        }

        nums.push_back(val);
        mp[val] = nums.size() - 1;

        return true;
    }

    // Remove value
    bool remove(int val) {
        if (mp.find(val) == mp.end()) {
            return false;
        }

        int index = mp[val];
        int lastValue = nums.back();

        nums[index] = lastValue;
        mp[lastValue] = index;

        nums.pop_back();
        mp.erase(val);

        return true;
    }

    // Get random value
    int getRandom() {
        uniform_int_distribution<int> dist(0, nums.size() - 1);
        int index = dist(rng);

        return nums[index];
    }

    // Display elements
    void display() {
        cout << "Elements: ";

        for (int x : nums) {
            cout << x << " ";
        }

        cout << endl;
    }
};

int main() {
    RandomizedSet obj;

    cout << "Insert 10: " << obj.insert(10) << endl;
    cout << "Insert 20: " << obj.insert(20) << endl;
    cout << "Insert 30: " << obj.insert(30) << endl;

    obj.display();

    cout << "Insert 20 again: " << obj.insert(20) << endl;

    cout << "Remove 20: " << obj.remove(20) << endl;

    obj.display();

    cout << "Random element: " << obj.getRandom() << endl;

    cout << "Remove 50: " << obj.remove(50) << endl;

    return 0;
}
