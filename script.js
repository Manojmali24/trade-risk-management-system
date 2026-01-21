function calculate() {
    let balance = document.getElementById("balance").value;
    let risk = document.getElementById("risk").value;
    let sl = document.getElementById("sl").value;

    let riskAmount = (balance * risk) / 100;
    let positionSize = riskAmount / sl;

    document.getElementById("result").innerHTML =
        "Risk Amount: ₹" + riskAmount +
        "<br>Position Size: " + positionSize.toFixed(2);
}
