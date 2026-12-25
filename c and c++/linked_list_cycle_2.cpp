#include <iostream>
using namespace std;

struct ListNode {
    int val;
    ListNode* next;

    ListNode(int x) {
        val = x;
        next = nullptr;
    }
};

ListNode* detectCycle(ListNode* head) {
    ListNode* slow = head;
    ListNode* fast = head;

    // Step 1: Detect whether a cycle exists
    while (fast != nullptr && fast->next != nullptr) {
        slow = slow->next;
        fast = fast->next->next;

        if (slow == fast) {
            // Step 2: Find the starting node of the cycle
            slow = head;

            while (slow != fast) {
                slow = slow->next;
                fast = fast->next;
            }

            return slow;
        }
    }

    return nullptr;
}

int main() {
    int n, pos;

    cout << "Enter number of nodes: ";
    cin >> n;

    if (n <= 0) {
        cout << "No cycle found." << endl;
        return 0;
    }

    ListNode* head = nullptr;
    ListNode* tail = nullptr;
    ListNode* nodes[100];

    cout << "Enter node values: ";

    for (int i = 0; i < n; i++) {
        int value;
        cin >> value;

        nodes[i] = new ListNode(value);

        if (head == nullptr) {
            head = nodes[i];
            tail = nodes[i];
        } else {
            tail->next = nodes[i];
            tail = nodes[i];
        }
    }

    cout << "Enter pos (-1 for no cycle): ";
    cin >> pos;

    if (pos >= 0 && pos < n) {
        tail->next = nodes[pos];
    }

    ListNode* result = detectCycle(head);

    if (result != nullptr) {
        cout << "Cycle starts at node with value: "
             << result->val << endl;
    } else {
        cout << "No cycle found." << endl;
    }

    return 0;
}
