class MinStack:
    def __init__(self):
        self.stack = []
        self.minStack = []

    def push(self, val: int) -> None:
        self.stack.append(val)
        if not self.minStack:
            self.minStack.append(val)
        else:
            minimum = min(val, self.minStack[-1])
            self.minStack.append(minimum)

    def pop(self) -> None:
        self.stack.pop()
        self.minStack.pop()

    def top(self) -> int:
        return self.stack[-1]

    def getMin(self) -> int:
        return self.minStack[-1]

minStack = MinStack()
minStack.push(-2)
minStack.push(0)
minStack.push(-3)

print("Minimum:", minStack.getMin())

minStack.pop()

print("Top:", minStack.top())
print("Minimun:", minStack.getMin())
