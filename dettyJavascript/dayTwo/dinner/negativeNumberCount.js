
negativeElementCount = (number) => {

    let negativeCounter = 0;

    for (let index = 0; index < number.length; index++) {

        if (number[index] < 0) {
            negativeCounter++;
        }
    }

    console.log("The number of negative numbers in an array is " + negativeCounter);
}


let number = [2, 4, -9, 3, 90, -25, -2, 1, 0, -9];

negativeElementCount(number);
