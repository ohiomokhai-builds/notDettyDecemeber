const prompt = require('prompt-sync')();

let number = Number(prompt("Enter any positive integer: "));

for (let index = 2; index <= number; index++) {

    let factorCount = 0;

    for (let factor = 1; factor <= index; factor++) {

        if (index % factor === 0) {
            factorCount++;
        }
    }

    if (factorCount === 2) {
        console.log(index);
    }
}
