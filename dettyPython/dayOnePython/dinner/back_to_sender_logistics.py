delivery = int(input("Enter number of delivery: "))

def back_to_sender_logistics(delivery):

    amount_per_parcel_one = 160
    amount_per_parcel_two = 200
    amount_per_parcel_three = 250
    amount_per_parcel_four = 500

    base_pay = 5000

    if delivery < 50:
        return delivery * amount_per_parcel_one + base_pay

    elif delivery >= 50 and delivery <= 59:
        return delivery * amount_per_parcel_two + base_pay

    elif delivery >= 60 and delivery <= 69:
        return delivery * amount_per_parcel_three + base_pay

    else:
        return delivery * amount_per_parcel_four + base_pay

print("Your total payment is:", back_to_sender_logistics(delivery))
