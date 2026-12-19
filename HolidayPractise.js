let originalNumber = 5837;

let number = originalNumber;

let reversedNumber = 0;

let count = 0;

while (number > 0) {

    let digit = number % 10;

    reversedNumber = reversedNumber * 10 + digit;

    number = Math.floor(number / 10);

    count++;

}

console.log(reversedNumber);

if (reversedNumber === originalNumber) {

    console.log("The number is a palindrome");

} else {

    console.log("The number is not a palindrome");

}


