
class Food:
    def getType(self):
        pass


class Pizza(Food):
    def getType(self):
        return "Someone ordered a Fast Food!"


class Cake(Food):
    def getType(self):
        return "Someone ordered a Dessert!"


class FoodFactory:

    def getFood(self, order):

        if order.lower() == "pizza":
            return Pizza()

        elif order.lower() == "cake":
            return Cake()


# Main program
order = input()

factory = FoodFactory()

food = factory.getFood(order)

print("The factory returned class", food.__class__.__name__)
print(food.getType())
