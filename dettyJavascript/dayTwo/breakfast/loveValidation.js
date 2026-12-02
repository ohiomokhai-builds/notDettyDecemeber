const prompt = require('prompt-sync')();

let loverFlowerPetalsOne = Number(prompt("Enter number of petals on your flower Timmy: "));
let loverFlowerPetalsTwo = Number(prompt("Enter number of petals on your flower Sarah: "));

loveValidation = (loverFlowerPetalsOne, loverFlowerPetalsTwo) => {

    if (loverFlowerPetalsOne % 2 === 0 && loverFlowerPetalsTwo % 2 !== 0) {
        return true;
    }
    else if (loverFlowerPetalsOne % 2 != 0 && loverFlowerPetalsTwo % 2 === 0) {
        return true;
    }
    else if (loverFlowerPetalsOne % 2 === 0 && loverFlowerPetalsTwo % 2 === 0) {
        return false;
    }
    else if (loverFlowerPetalsOne % 2 !== 0 && loverFlowerPetalsTwo % 2 !== 0) {
        return false;
    }
    else {
        return "Invalid Input"; 
    }
}

console.log(loveValidation(loverFlowerPetalsOne, loverFlowerPetalsTwo));
