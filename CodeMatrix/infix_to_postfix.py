stack = []
top = -1

def push(item):
    global top

    top += 1
    stack.append(item)


def pop():
    global top

    item = stack.pop()
    top -= 1
    return item


def prec(symb):

    if symb == '#':
        return -1

    elif symb in ('(', ')'):
        return 0

    elif symb in ('+', '-'):
        return 1

    elif symb in ('*', '/', '%'):
        return 2

    elif symb in ('^', '$'):
        return 3

    return -1


def evaluate(infix):

    global top

    postfix = []
    stack.clear()
    top = -1

    push('#')

    for symb in infix:

        if symb == '(':
            push(symb)

        elif symb == ')':
            temp = pop()

            while temp != '(':
                postfix.append(temp)
                temp = pop()

        elif symb in ('+', '-', '*', '/', '%', '^', '$'):

            while prec(stack[top]) >= prec(symb):
                temp = pop()
                postfix.append(temp)

            push(symb)

        else:
            postfix.append(symb)

    while top > 0:
        temp = pop()
        postfix.append(temp)

    return ''.join(postfix)


# Main program

infix = input("Enter the valid infix expression: ")

postfix = evaluate(infix)

print("\nThe entered infix expression is:")
print(infix)

print("\nThe corresponding postfix expression is:")
print(postfix)
