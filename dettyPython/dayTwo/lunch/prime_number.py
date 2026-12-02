
number = int(input("Enter any positive integer: "))

print("Prime numbers:")

for index in range(2, number + 1):

    factor_count = 0

    for factor in range(1, index + 1):

        if index % factor == 0:
            factor_count += 1

    if factor_count == 2:
        print(index)
