const ouputBox = document.getElementById("output")

let operands = [];
let currentOperand = "";
let currentOperator = ""; // variable to store the operation

const numClick = (num)=>{
    if(currentOperand === "")
        ouputBox.textContent = "";

    ouputBox.textContent += num
    currentOperand = ouputBox.textContent
}

// Numbers 0-9
document.getElementById("btn0").addEventListener("click", () => numClick(0))
document.getElementById("btn1").addEventListener("click", () => numClick(1))
document.getElementById("btn2").addEventListener("click", () => numClick(2))
document.getElementById("btn3").addEventListener("click", () => numClick(3))
document.getElementById("btn4").addEventListener("click", () => numClick(4))
document.getElementById("btn5").addEventListener("click", () => numClick(5))
document.getElementById("btn6").addEventListener("click", () => numClick(6))
document.getElementById("btn7").addEventListener("click", () => numClick(7))
document.getElementById("btn8").addEventListener("click", () => numClick(8))
document.getElementById("btn9").addEventListener("click", () => numClick(9))

// Logic for Operator Buttons
const handleOperator = (op) => {
    if(currentOperand === "") return;

    operands.push(parseFloat(currentOperand));
    currentOperator = op; // Store the operator (+, -, x, or /)
    currentOperand = ""; 
}

document.getElementById("btnplus").addEventListener("click", () => handleOperator("+"))
document.getElementById("btnminus").addEventListener("click", () => handleOperator("-"))
document.getElementById("btnmultiply").addEventListener("click", () => handleOperator("x"))
document.getElementById("btndivide").addEventListener("click", () => handleOperator("/"))

// Clear Button
document.getElementById("btnclear").addEventListener("click", () => {
    operands = [];
    currentOperand = "";
    currentOperator = "";
    ouputBox.textContent = "0";
})

document.getElementById("btnequal").addEventListener("click", ()=>{
    if(currentOperand !== ""){
        operands.push(parseFloat(currentOperand))
        currentOperand = "";
    }

    // logic for the operators
    let result = operands[0]; 
    
    // starts from the second number in the array
    for(let i = 1; i < operands.length; i++){
        if(currentOperator === "+") result += operands[i];
        if(currentOperator === "-") result -= operands[i];
        if(currentOperator === "x") result *= operands[i];
        if(currentOperator === "/") result /= operands[i];
    }

    ouputBox.textContent = result;
    operands = []; 
    currentOperator = "";
});