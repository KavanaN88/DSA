
def simplifyPath(path):

    stack = []

    # Split path using slash
    folders = path.split("/")

    for folder in folders:

        if folder == "" or folder == ".":
            continue

        elif folder == "..":

            if stack:
                stack.pop()

        else:
            stack.append(folder)

    # Build simplified path
    return "/" + "/".join(stack)


# Main program
path = "/home/user/Documents/../Pictures"

result = simplifyPath(path)

print("Original Path:", path)
print("Simplified Path:", result)
