// Abstract Class
class Debt {
    constructor(name, amount) {
        if (this.constructor === Debt) {
            throw new Error("Abstract Class 'Debt' cannot be instantiated directly");
        }
        this.name = name;
        this.amount = amount;
        this.isPaid = false;
    }

    render() {
        throw new Error("Method 'render()' must be implemented by subclasses");
    }
}

// Subclass
class PersonalDebt extends Debt {
    constructor(name, amount) {
        super(name, amount);
    }

    render() {
        const utangList = document.getElementById("utang-list");
        const item = document.createElement("li");
        item.className = "debt-item";
        
        item.innerHTML = `
            <div class="debt-info">
                <strong>👤 ${this.name}</strong> - ₱${this.amount}
            </div>
            <div class="action-btns">
                <button class="paid-btn">Paid</button>
                <button class="del-btn">Delete</button>
            </div>
        `;

        // Mark as Paid Logic
        const paidBtn = item.querySelector(".paid-btn");
        paidBtn.addEventListener("click", () => {
            this.isPaid = !this.isPaid;
            const info = item.querySelector(".debt-info");
            if (this.isPaid) {
                info.classList.add("paid-text");
                paidBtn.textContent = "Undo";
            } else {
                info.classList.remove("paid-text");
                paidBtn.textContent = "Paid";
            }
        });

        // Delete Logic
        const delBtn = item.querySelector(".del-btn");
        delBtn.addEventListener("click", () => {
            item.remove();
        });

        utangList.appendChild(item);
    }
}

// Function to handle adding the debt
function addUtang() {
    const nameField = document.getElementById("txt-name");
    const amountField = document.getElementById("txt-amount");
    
    let name = nameField.value;
    let amount = amountField.value;

    if (name.trim() === "" || amount.trim() === "") return;

    const newUtang = new PersonalDebt(name, amount);
    newUtang.render();

    nameField.value = "";
    amountField.value = "";
    nameField.focus();
}

// Event Listeners
document.getElementById("btn-add").addEventListener("click", addUtang);

document.getElementById("txt-amount").addEventListener("keydown", (event) => {
    if (event.key == "Enter") addUtang();
});