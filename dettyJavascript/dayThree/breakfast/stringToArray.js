const prompt = require('prompt-sync')();
let word = prompt("Enter any word: ");

stringToStringArray = (word) =>  {
    let array = word.split(" ");
    console.log(array);
}

stringToStringArray(word);
