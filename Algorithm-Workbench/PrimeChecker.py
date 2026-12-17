
class Prime:

    def checkPrime(self, *numbers):

        for num in numbers:

            if num < 2:
                continue

            is_prime = True

            for i in range(2, int(num ** 0.5) + 1):

                if num % i == 0:
                    is_prime = False
                    break

            if is_prime:
                print(num, end=" ")

        print()


# Main program
if __name__ == "__main__":

    n1 = int(input())
    n2 = int(input())
    n3 = int(input())
    n4 = int(input())
    n5 = int(input())

    obj = Prime()

    obj.checkPrime(n1)
    obj.checkPrime(n1, n2)
    obj.checkPrime(n1, n2, n3)
    obj.checkPrime(n1, n2, n3, n4, n5)
