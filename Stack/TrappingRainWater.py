
def trap(height):

    stack = []
    water = 0

    for i in range(len(height)):

        while stack and height[i] > height[stack[-1]]:

            bottom = stack.pop()

            if not stack:
                break

            left = stack[-1]

            distance = i - left - 1

            bounded_height = min(height[i], height[left]) - height[bottom]

            water += distance * bounded_height

        stack.append(i)

    return water


# Main program
height = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1]

result = trap(height)

print("Height:", height)
print("Trapped Rain Water:", result)
