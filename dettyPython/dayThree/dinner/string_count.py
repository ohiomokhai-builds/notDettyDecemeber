sentence = input("Enter any word: ")

word = sentence.split()

count = 0

for index in range(len(word)):

    if len(word[index]) > 5:

        count += 1

print(count)
