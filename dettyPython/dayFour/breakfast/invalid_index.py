
def index_invalid(array):

    invalid = -1

    for index in range(len(array)):

        if array[index] != "great":

            print(invalid)


word = input("Enter the word: ")

array = [word]

index_invalid(array)
