let sentence = prompt("Enter any word: ");

let word = sentence.trim().split(/\s+/);

let count = 0;

for (let index = 0; index < word.length; index++) {

    if (word[index].length > 5) {

        count++;
    }
}

console.log(count);
