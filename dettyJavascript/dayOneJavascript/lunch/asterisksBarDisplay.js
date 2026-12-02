const prompt = require('prompt-sync')();

let numberArray = [];

let vanillaIndex = 0;

let number = Number(prompt("Enter any number (22 to exit): "));

while (number !== 22) {

    if (number > 15 || number < 1) {
        console.log("Invalid Input! Enter a number between 1 and 15.");
        break;
    }

    numberArray[vanillaIndex] = number;

    vanillaIndex++;

    number = Number(prompt("Enter any number: "));
}

if (number === 22) {
    console.log("YOU ARE LOGGED OUT");
}

for (let outerIndex = 0; outerIndex < vanillaIndex; outerIndex++) {

    for (let innerIndex = numberArray[outerIndex]; innerIndex > 0; innerIndex--) {
        process.stdout.write("*");
    }

    console.log();
}
