
number = int(input("Enter any number (22 to exit): "))

while number != 22:

    if number > 15 or number < 1:
        print("Invalid Input! Enter a number between 1 and 15.")
        break

    for inner_index in range(number):
        print("*", end="")

    print()

    number = int(input("Enter any number: "))

if number == 22:
    print("YOU ARE LOGGED OUT")
