#include <stdio.h>
#include <stdlib.h>

struct ListNode {
    int val;
    struct ListNode* next;
};

struct ListNode* detectCycle(struct ListNode* head) {
    struct ListNode* slow = head;
    struct ListNode* fast = head;

    // Step 1: Detect cycle
    while (fast != NULL && fast->next != NULL) {
        slow = slow->next;
        fast = fast->next->next;

        if (slow == fast) {
            // Step 2: Find cycle starting node
            slow = head;

            while (slow != fast) {
                slow = slow->next;
                fast = fast->next;
            }

            return slow;
        }
    }

    return NULL;
}

int main() {
    int n, pos;

    printf("Enter number of nodes: ");
    scanf("%d", &n);

    if (n <= 0 || n > 100) {
        printf("Invalid number of nodes.\n");
        return 0;
    }

    struct ListNode* head = NULL;
    struct ListNode* tail = NULL;
    struct ListNode* nodes[100];

    printf("Enter node values: ");

    for (int i = 0; i < n; i++) {
        nodes[i] = malloc(sizeof(struct ListNode));

        scanf("%d", &nodes[i]->val);
        nodes[i]->next = NULL;

        if (head == NULL) {
            head = nodes[i];
            tail = nodes[i];
        } else {
            tail->next = nodes[i];
            tail = nodes[i];
        }
    }

    printf("Enter pos (-1 for no cycle): ");
    scanf("%d", &pos);

    if (pos >= 0 && pos < n) {
        tail->next = nodes[pos];
    }

    struct ListNode* result = detectCycle(head);

    if (result != NULL) {
        printf("Cycle starts at node with value: %d\n",
               result->val);
    } else {
        printf("No cycle found.\n");
    }

    return 0;
}
