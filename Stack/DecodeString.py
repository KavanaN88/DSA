def decodeString(s):
    countStack = []
    stringStack = []

    currentString = ""
    number = 0

    for ch in s:
        if ch.isdigit():
            number = number * 10 + int(ch)

        elif ch == '[':
            countStack.append(number)
            stringStack.append(currentString)

            number = 0
            currentString = ""

        elif ch == ']':
            repeat = countStack.pop()
            previousString = stringStack.pop()

            currentString = previousString + currentString * repeat

        else:
            currentString += ch

    return currentString


# Main program
s = input("Enter encoded string: ")

result = decodeString(s)

print("Decoded string:", result)
