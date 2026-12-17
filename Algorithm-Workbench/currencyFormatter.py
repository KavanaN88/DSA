
# Read the amount
payment = float(input())

# Format the number with commas and 2 decimal places
amount = format(payment, ",.2f")

# Add currency symbols
us = "$" + amount
india = "Rs." + amount
china = "￥" + amount

# Change the format for France
france = amount.replace(",", " ").replace(".", ",") + " €"

# Print the results
print("US:", us)
print("India:", india)
print("China:", china)
print("France:", france)
