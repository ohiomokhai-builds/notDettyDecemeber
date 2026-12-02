public class ATMSimulator {

    public static void main(String... args) {

        java.util.Scanner input = new java.util.Scanner(System.in);

        double balance = 1000;
        String stop = "";

        while (!stop.equals("exit") && !stop.equals("0")) {

            String menu = """
                    ======= MENU =========
                        1. Deposit
                        2. Withdraw
                        3. Check Balance
                    ====== ******* =======
                    """;

            System.out.println(menu);

            System.out.println("Enter any of the menu options to proceed:");
            String menuOption = input.nextLine();

            switch (menuOption) {

                case "1" -> {
                    System.out.println("Welcome! Enter amount to deposit:");
                    double depositFigure = input.nextDouble();
                    input.nextLine();

                    if (depositFigure > 0) {
                        balance += depositFigure;
                        System.out.println("Amount deposited successfully!");
                    } else {
                        System.out.println("Invalid deposit amount! Try again!");
                    }
                }

                case "2" -> {
                    System.out.println("Welcome! Let's check if you are eligible to withdraw.");
                    System.out.println("Enter amount to withdraw: ");

                    double withdrawal = input.nextDouble();
                    input.nextLine();

                    if (withdrawal > 0 && balance >= withdrawal) {
                        balance -= withdrawal;
                        System.out.println("Withdrawal Successful!");
                    } else {
                        System.out.println("Insufficient Funds, PLease deposit and try again!");
                    }
                }

                case "3" -> {
                    System.out.printf("Your current balance is: %.2f%n", balance);
                }

                default -> {
                    System.out.println("Invalid Input");
                }
            }

            System.out.println("To exit, enter '0' or 'exit'. To continue, enter '#':");
            stop = input.nextLine();
        }

        System.out.println("Thank you for your service. Exiting...");
    }
}

