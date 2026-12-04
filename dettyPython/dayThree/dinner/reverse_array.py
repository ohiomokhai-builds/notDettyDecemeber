number = [1, 9, 2, 4, 7, 15, 33, 8, 2, 7]

back_index = len(number) - 1

for index in range(len(number) // 2):

    temp = number[index]

    number[index] = number[back_index]

    number[back_index] = temp

    back_index -= 1

print (number)
