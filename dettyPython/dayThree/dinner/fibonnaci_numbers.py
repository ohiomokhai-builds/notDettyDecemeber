
first_number = 0
second_number = 1

print("The First 100 Fibonacci Numbers:")

for index in range(1, 101):

    print(first_number, end=" ")

    next_number = first_number + second_number

    first_number = second_number
    second_number = next_number
