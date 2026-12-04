let number = [1, 9, 2, 4, 7, 15, 33, 8, 2, 7];

let backIndex = number.length - 1;

for (let index = 0; index < number.length / 2; index++) {

    let temp = number[index];

    number[index] = number[backIndex];

    number[backIndex] = temp;

    backIndex--;
}

console.log(number);
