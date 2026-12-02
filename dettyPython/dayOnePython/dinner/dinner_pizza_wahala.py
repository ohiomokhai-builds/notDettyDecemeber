menu = """ 
                                      ORDER MENU 
               Pizza type          Number of Slices        Price per box
            1. Sapa size                  4                    2,500
            2. Small Money                6                    2,900
            3. Big boys                   8                    4,000
            4. Odogwu                     12                   5,200
        """

print(menu)

number_of_people = int(input("Enter number of person: "))
menu_order = input("Enter MENU number: ")

sapa_size = 4
small_money = 6
big_boys = 8
odogwu = 12

number_of_boxes = 0
number_of_leftover_slices = 0
price = 0

match (menu_order):
    case "1":
        if number_of_people % sapa_size == 0:
            number_of_boxes = number_of_people // sapa_size
        else:
            number_of_boxes = guest_numbers // sapa_size + 1
            number_of_leftover_slices = number_of_boxes * sapa_size - number_of_people
            price = number_of_boxes * 2500
    case "2":
        if number_of_people % small_money == 0:
           number_of_boxes = number_of_people // small_money
        else:
            number_of_boxes = number_of_people // small_money
            number_of_leftover_slices = number_of_boxes * small_money - number_of_people
            price = number_of_boxes * 2900
    case "3":
        if number_of_people % big_boys == 0:
            number_of_boxes = number_of_people // big_boys
        else:
            number_of_boxes = number_of_people // big_boys + 1
            number_of_leftover_slices = number_of_boxes * big_boys - number_of_people
            price = number_of_boxes * 4000 
    case "4":
        if number_of_people % odogwu == 0:
            number_of_boxes = number_of_people // odogwu
        else:
            number_of_boxes = number_of_people // odogwu + 1
            number_of_leftover_slices = number_of_boxes * odogwu - number_of_people
            price = number_of_boxes * 5200
    case _:
        print("Invalid Input!")
        
print("The number Of boxe(s) of pizza to buy = ", number_of_boxes)
print("The number of leftover slices = ", number_of_leftover_slices)
print("The price is = ", price)
    








