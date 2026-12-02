const prompt = require("prompt-sync")();

console.log("Hello there! Welcome to the SECRET Number guessing game!");

let guessNumber = 25;
let count = 0;
let number;

while (number !== guessNumber) {

    number = Number(prompt("Enter any number: "));
    count++;

    if (number > guessNumber) {
        console.log("Guess too high!");

    } else if (number < guessNumber) {
        console.log("Guess too low!");

    } else {
        console.log("HURRAY! YOU GUESSED IT!!");
    }
}
