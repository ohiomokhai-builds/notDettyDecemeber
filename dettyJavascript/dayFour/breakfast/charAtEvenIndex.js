
const prompt = require('prompt-sync')();
let word = prompt("Enter word: ");

function = (word) => {

    for (let index = 0; index < word.length; index++) {

        if (index % 2 === 0) {

            let even = word.charAt(index);

            console.log(even);
        }
    }

});
