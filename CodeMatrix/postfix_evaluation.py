top = -1
s = [0] * 20


# Push operation
def push(item):
    global top

    top = top + 1
    s[top] = item


# Pop operation
def pop():
    global top

    item = s[top]
    top = top - 1
    return item


# Power operation
def power(base, exponent):
    result = 1

    for i in range(exponent):
        result = result * base

    return result


# Main program
print("Enter a valid postfix expression:")
postfix = input()

for symb in postfix:

    if symb.isdigit():

        push(int(symb))

    else:

        op2 = pop()
        op1 = pop()

        if symb == '+':
            push(op1 + op2)

        elif symb == '-':
            push(op1 - op2)

        elif symb == '*':
            push(op1 * op2)

        elif symb == '/':
            push(int(op1 / op2))

        elif symb == '%':
            push(op1 % op2)

        elif symb == '^' or symb == '$':
            push(power(op1, op2))

        else:
            print("Invalid operator!")
            break

res = pop()

print("\nResult =", res)
