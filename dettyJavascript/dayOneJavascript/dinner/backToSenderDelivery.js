const prompt = require('prompt-sync')();
let delivery = Number(prompt("Enter number of delivery: "));

backToSenderLogistics = (delivery) => {

    let amountPerParcelOne = 160;
    let amountPerParcelTwo = 200;
    let amountPerParcelThree = 250;
    let amountPerParcelFour = 500;

    let basePay = 5000;

    if (delivery < 50) {
        return delivery * amountPerParcelOne + basePay;
    }

    else if (delivery >= 50 && delivery <= 59) {
        return delivery * amountPerParcelTwo + basePay;
    }

    else if (delivery >= 60 && delivery <= 69) {
        return delivery * amountPerParcelThree + basePay;
    }

    else {
        return delivery * amountPerParcelFour + basePay;
    }
}

console.log("Your total payment is: " + backToSenderLogistics(delivery));
