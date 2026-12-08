
def dailyTemperatures(temperatures):
    n = len(temperatures)

    answer = [0] * n
    stack = []

    for i in range(n):

        while stack and temperatures[i] > temperatures[stack[-1]]:

            previous_index = stack.pop()

            answer[previous_index] = i - previous_index

        stack.append(i)

    return answer


# Main program
temperatures = [73, 74, 75, 71, 69, 72, 76, 73]

result = dailyTemperatures(temperatures)

print("Temperatures:", temperatures)
print("Answer:", result)
