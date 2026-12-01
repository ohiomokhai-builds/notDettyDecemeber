word = " 123 The lord is good"

def lower_to_upper_case (word):

	new_upper_case = ""

	upper_case = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
	lower_case = "abcdefghijklmnopqrstuvwxyz"

	for char in word:

		for index in range (26):
		
		    if char == lower_case[index]:
		        char = upper_case[index]
		        break
		        
		new_upper_case = new_upper_case + char

	return new_upper_case

print(lower_to_upper_case(word))
