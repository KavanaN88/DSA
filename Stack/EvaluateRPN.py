
def evalRPN(tokens):

    stack = []

    for ch in tokens:

        if ch not in "+-*/":
            stack.append(int(ch))

        else:
            b = stack.pop()
            a = stack.pop()

            if ch == '+':
                result = a + b

            elif ch == '-':
                result = a - b

            elif ch == '*':
                result = a * b

            else:
                result = int(a / b)

            stack.append(result)

    return stack[-1]


# Main program
tokens = ["2", "1", "+", "3", "*"]

result = evalRPN(tokens)

print("Result:", result)
