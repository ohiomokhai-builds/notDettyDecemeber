
const prompt = require("prompt-sync")();

let string = prompt("Enter any word: ");

 lowerCaseConversion = (string) => {

	let newUpperCase = "";
	let char = "";

	upperCase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	lowerCase = "abcdefghijklmnopqrstuvwxyz";

	for (let index = 0; index < string.length; index++) {

		for (let indexTwo = 0; indexTwo < lowerCase.length; indexTwo++) {

				if (string[index] == lowerCase[indexTwo]) {
					char = upperCase[indexTwo];
					break;
				}
				if (string[index] == " " || Number(string[index]) != NaN){
				    char = string[index];
				}

			}

		newUpperCase = newUpperCase + char;
	}

return newUpperCase;

}

console.log(lowerCaseConversion(string));
