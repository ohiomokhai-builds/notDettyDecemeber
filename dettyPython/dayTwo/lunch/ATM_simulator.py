balance = 1000
stop = ""

while stop != "exit" and stop != "0":

    menu = """
    ======= MENU =========
        1. Deposit
        2. Withdraw
        3. Check Balance
    ====== ******* =======
    """

    print(menu)

    menu_option = input("Enter any menu option: ")

    match menu_option:

        case "1":
            deposit_figure = float(input("Enter amount to deposit: "))

            if deposit_figure > 0:
                balance += deposit_figure
                print("Amount deposited successfully!")
            else:
                print("Invalid deposit amount.")

        case "2":
            print(f"Your current balance is: {balance:.2f}")

            withdrawal = float(input("Enter amount to withdraw: "))

            if withdrawal > 0 and balance >= withdrawal:
                balance -= withdrawal
                print("Withdrawal successful!")
            else:
                print("Insufficient funds or invalid amount.")

        case "3":
            print(f"Your current balance is: {balance:.2f}")

        case _:
            print("Invalid input.")

    stop = input(
        "To exit, enter '0' or 'exit'. To continue, enter '#': ")

print("Thank you for your service. Exiting...")
