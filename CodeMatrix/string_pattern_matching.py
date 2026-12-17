# Function to perform pattern matching
def stringmatch(str1, pat, rep):

    res = []
    c = 0
    flag = 0

    while c < len(str1):

        m = c
        i = 0

        # Check whether pattern matches
        while (m < len(str1) and
               i < len(pat) and
               str1[m] == pat[i]):

            m += 1
            i += 1

        # Pattern found
        if i == len(pat):

            flag = 1

            # Copy replacement string
            for k in range(len(rep)):
                res.append(rep[k])

            # Move past matched pattern
            c = m

        else:

            # Copy original character
            res.append(str1[c])
            c += 1

    result = ""

    # Construct final string manually
    for ch in res:
        result += ch

    return result, flag


# Main program
def main():

    str1 = input("Enter the main string:")
    pat = input("\nEnter the pat string:")
    rep = input("\nEnter the replace string:")

    print("\nThe string before pattern match is:")
    print(str1)

    if len(pat) == 0:
        print("Pattern string cannot be empty")
    else:

        res, flag = stringmatch(str1, pat, rep)

        if flag == 1:
            print("\nThe string after pattern match and replace is:")
            print(res)
        else:
            print("\nPattern string is not found")


if __name__ == "__main__":
    main()
