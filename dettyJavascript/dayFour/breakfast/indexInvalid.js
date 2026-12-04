
const prompt = require('prompt-sync');

let word = prompt("Enter the word: ");

function = (word) => {

    let array = [word];

    indexInvalid(array);

    input.close();
});


indexInvalid = (array) => {

    let invalid = -1;

    for (let index = 0; index < array.length; index++) {

        if (array[index] !== "great") {

            console.log(invalid);
        }
    }
}
