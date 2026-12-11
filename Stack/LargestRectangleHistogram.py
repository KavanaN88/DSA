
def largestRectangleArea(heights):

    stack = []
    max_area = 0

    for i in range(len(heights) + 1):

        # Treat the final height as 0
        current_height = heights[i] if i < len(heights) else 0

        while stack and heights[stack[-1]] > current_height:

            height = heights[stack.pop()]

            if not stack:
                width = i
            else:
                width = i - stack[-1] - 1

            area = height * width

            max_area = max(max_area, area)

        stack.append(i)

    return max_area


# Main program
heights = [2, 1, 5, 6, 2, 3]

result = largestRectangleArea(heights)

print("Heights:", heights)
print("Largest Rectangle Area:", result)
