const prompt = require("prompt-sync")();
console.log("Hello there! Welcome to the SECRET Number guessing game!");

let number = Number(prompt("Enter any number: "));

    let guessNumber = 25
    let count = 0;
    count++;
    
    if (number > guessNumber) {
        console.log("Guess too high");
    } else if (number < guessNumber) {
        console.log("Guess too low");
    } else if (number === guessNumber) {
        console.log("HURRAY! YOU GUESSED IT!!");
    }
    
    for (let counter = 0;  counter < count; counter++) {
    
        number = Number(prompt("Enter any number: "));
        if (number > guessNumber) {
            console.log("Guess too high!");
        } else if (number < guessNumber) {
            console.log("Guess too low!");
        } else if (number === guessNumber){
            console.log("HURRAY! YOU GUESSED IT!!");
            break;
        }
    }

