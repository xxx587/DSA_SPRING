const numbers = Array.from({ length: 17 }, (ele, i) => i + 1);

console.log(numbers);
numbers.forEach((ele, i) => {
    console.log("요소출력" + ele + "인덱스 출력" + i);
});


function pickRandomAndRemove(numbers) {
    const index = Math.floor(Math.random() * arr.length);
    return arr.splice(index, 1)[0];
}

let i = 1;
while (numbers.length > 0) {
    const n = pickRandomAndRemove(numbers);
    console.log(n);
}

document.getElementById(`td${i}`).textContent = n;