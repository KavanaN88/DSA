#include <stdio.h>
#include <stdlib.h>
#include <stdbool.h>

#define MAX 200005

typedef struct {
    int nums[MAX];
    int size;

    int keys[MAX];
    int values[MAX];
    int state[MAX];
} RandomizedSet;

int hashFunction(int key) {
    unsigned int x = (unsigned int)key;
    x ^= x >> 16;
    x *= 0x7feb352d;
    x ^= x >> 15;
    x *= 0x846ca68b;
    x ^= x >> 16;
    return x % MAX;
}

int findKey(RandomizedSet *obj, int key) {
    int index = hashFunction(key);

    while (obj->state[index] != 0) {
        if (obj->state[index] == 1 &&
            obj->keys[index] == key) {
            return index;
        }

        index = (index + 1) % MAX;
    }

    return -1;
}

void init(RandomizedSet *obj) {
    obj->size = 0;

    for (int i = 0; i < MAX; i++) {
        obj->state[i] = 0;
    }
}

bool insert(RandomizedSet *obj, int val) {
    if (findKey(obj, val) != -1) {
        return false;
    }

    obj->nums[obj->size] = val;

    int index = hashFunction(val);

    while (obj->state[index] == 1) {
        index = (index + 1) % MAX;
    }

    obj->keys[index] = val;
    obj->values[index] = obj->size;
    obj->state[index] = 1;

    obj->size++;

    return true;
}

bool removeValue(RandomizedSet *obj, int val) {
    int index = findKey(obj, val);

    if (index == -1) {
        return false;
    }

    int position = obj->values[index];
    int last = obj->nums[obj->size - 1];

    obj->nums[position] = last;

    int lastIndex = findKey(obj, last);

    if (lastIndex != -1) {
        obj->values[lastIndex] = position;
    }

    obj->state[index] = 2;
    obj->size--;

    return true;
}

int getRandom(RandomizedSet *obj) {
    int index = rand() % obj->size;
    return obj->nums[index];
}

int main() {
    RandomizedSet obj;

    init(&obj);
    srand(42);

    printf("Insert 10: %s\n", insert(&obj, 10) ? "true" : "false");
    printf("Insert 20: %s\n", insert(&obj, 20) ? "true" : "false");
    printf("Insert 30: %s\n", insert(&obj, 30) ? "true" : "false");

    printf("Remove 20: %s\n", removeValue(&obj, 20) ? "true" : "false");

    printf("Random element: %d\n", getRandom(&obj));

    return 0;
}
