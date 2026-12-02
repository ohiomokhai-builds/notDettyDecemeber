const prompt = require("prompt-sync")();
const input = prompt

    let balance = 1000;
    let stop = "";

    while (stop !== "exit" && stop !== "0") {

        const menu = `
        ======= MENU =========
            1. Deposit
            2. Withdraw
            3. Check Balance
        ====== ******* =======
        `;

        console.log(menu);

        let menuOption = prompt("Enter any menu option: ");

        switch (menuOption) {
            case "1": {
                let despositFigure = Number(prompt("Enter amount to deposit: "));
                if (depositFigure > 0) {
                    balance += depositFigure;
                    console.log("Amount deposited successfully!");
                } else {
                    console.log("Invalid deposit amount.");
                }
                break;
            }

            case "2": {
                let withdrawal = Number(prompt("Enter amount to withdraw: "));
                if (withdrawal > 0 && balance >= withdrawal) {
                    balance -= withdrawal;
                    console.log("Withdrawal successful!");
                } else {
                    console.log("Insufficient funds or invalid amount.");
                }
                break;
            }
            
            case "3": {
                console.log(`Your current balance is: ${balance.toFixed(2)}`);
                break;
            }

            default: {
                console.log("Invalid input.");
            }
        }

        let exit = prompt("To exit, enter '0' or 'exit'. To continue, enter '#': ");
        stop = exit
        console.log("Thank you for your service. Exiting...");
    }
