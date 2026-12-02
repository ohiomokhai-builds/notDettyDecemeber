const prompt = require('prompt-sync')();

const menu = `                                ORDER MENU        
            Pizza type          Number of Slices       Price per box         
            1. Sapa size                 4                   2,500         
            2. Small Money               6                  2,900         
            3. Big boys                  8                  4,000         
            4. Odogwu                   12                  5,200`;

console.log(menu);

let numberOfPeople = Number(prompt("Enter number of persons: "));
let menuOrder = Number(prompt("Enter MENU number: "));

let slicesPerBox = 0;
let pricePerBox = 0;

let numberOfBoxes = 0;
let leftoverSlices = 0;
let totalPrice = 0;

switch (menuOrder) {
    case 1:
        slicesPerBox = 4;
        pricePerBox = 2500;
        break;
    case 2:
        slicesPerBox = 6;
        pricePerBox = 2900;
        break;
    case 3:
        slicesPerBox = 8;
        pricePerBox = 4000;
        break;
    case 4:
        slicesPerBox = 12;
        pricePerBox = 5200;
        break;
    default:
    console.log("Invalid Input!");
}

if (slicesPerBox !== 0) {

numberOfBoxes = Math.floor(numberOfPeople / slicesPerBox);

if (numberOfPeople % slicesPerBox !== 0) {
    numberOfBoxes++;
}

leftoverSlices = (numberOfBoxes * slicesPerBox) - numberOfPeople;

totalPrice = numberOfBoxes * pricePerBox;

console.log("Number of boxes to buy =", numberOfBoxes);
console.log("Number of leftover slices =", leftoverSlices);
console.log("Total price =", totalPrice);

}
