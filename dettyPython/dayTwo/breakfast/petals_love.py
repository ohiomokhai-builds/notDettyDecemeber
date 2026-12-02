lover_flower_petals_one = int(input("Enter number of petals on your flower timmy: "))
lover_flower_petals_two = int(input("Enter number of petals on your flower sarah: "))

def love_validation(lover_flower_petals_one, lover_flower_petals_two):
    if lover_flower_petals_one % 2 == 0 and lover_flower_petals_two % 2 != 0:
        return True
    elif lover_flower_petals_one % 2 != 0 and lover_flower_petals_two % 2 == 0:
        return True
    elif lover_flower_petals_one % 2 == 0 and lover_flower_petals_two % 2 == 0:
        return False
    elif lover_flower_petals_one % 2 != 0 and lover_flower_petals_two % 2 != 0:
        return False
    else:
        return "Invalid input!!"

print(love_validation(lover_flower_petals_one, lover_flower_petals_two))
