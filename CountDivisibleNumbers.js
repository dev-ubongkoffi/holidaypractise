let divideBy5 = 0;
let divideBy7 = 0;

for (let count = 1; count <= 100; count++) {

    if (count % 5 === 0) {
        divideBy5++;
    }

    if (count % 7 === 0) {
        divideBy7++;
    }
}

console.log("Numbers divisible by 5: " + divideBy5);
console.log("Numbers divisible by 7: " + divideBy7);
