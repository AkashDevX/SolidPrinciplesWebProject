<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Generate Bill - Synex Outlet Store</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css"> <!-- Font Awesome for icons -->
    <style>
        /* Global Styling */
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }

        body {
            background: linear-gradient(135deg, #1d3557, #457b9d, #a8dadc, #f1faee, #e63946);
            background-size: 300% 300%;
            animation: gradientShift 15s ease infinite;
            color: #f8f9fa;
            font-family: 'Poppins', sans-serif;
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            flex-direction: column;
            position: relative;
            padding: 20px;
        }

        @keyframes gradientShift {
            0% { background-position: 0% 50%; }
            50% { background-position: 100% 50%; }
            100% { background-position: 0% 50%; }
        }

        /* Container Styling */
        .container {
            width: 80%;
            max-width: 800px;
            background: rgba(0, 0, 0, 0.7);
            padding: 40px;
            border-radius: 12px;
            box-shadow: 0px 4px 10px rgba(0, 0, 0, 0.3);
            text-align: left;
            margin: 20px 0;
        }

        h1 {
            font-size: 2.5em;
            color: #ffffff;
            margin-bottom: 20px;
            text-align: center;
            text-shadow: 2px 2px 10px rgba(0, 0, 0, 0.5);
        }

        label {
            display: block;
            font-weight: bold;
            color: #ffffff;
        }

        .item {
            display: flex;
            justify-content: space-between;
            margin-bottom: 20px;
        }

        .item input {
            flex-basis: 30%;
            padding: 10px;
            border: none;
            border-radius: 5px;
            background: rgba(255, 255, 255, 0.8);
            font-size: 1em;
            margin-right :10px;
        }

        .cash-tendered, .discount-rate {
            width: 100%;
            height: 40px;
            padding: 10px;
            border: none;
            border-radius: 5px;
            background: rgba(255, 255, 255, 0.8);
            font-size: 1.1em;
            margin-bottom: 10px;
        }

        .add-item-btn {
            background: #e63946;
            width:100px;
            color: #ffffff;
            padding: 5px 10px;
            border: none;
            border-radius: 5px;
            font-size: 15px;
            cursor: pointer;
            margin-bottom: 20px;
        }

        .add-item-btn:hover {
            background: #d62839;
        }

        button {
            background: #e63946;
            color: #ffffff;
            padding: 15px;
            border: none;
            border-radius: 5px;
            font-size: 1.2em;
            cursor: pointer;
            width: 100%;
        }

        button:hover {
            background: #d62839;
        }

        .message {
            margin-top: 20px;
            padding: 10px;
            background: rgba(255, 255, 255, 0.8);
            border-radius: 5px;
            color: #333;
            text-align: center;
            font-size: 1.2em;
            width:150px;
        }
    </style>

    <script>
        // Simulated item data (Item Code -> Item Name and Price)
        const itemsData = {
            '001': {name: 'Item 1', price: 10},
            '002': {name: 'Item 2', price: 15},
            '003': {name: 'Item 3', price: 20}
        };

        let totalBill = 0;

        // Function to add new item input fields
        function addItemFields() {
            const container = document.getElementById("itemsContainer");
            const itemDiv = document.createElement("div");
            itemDiv.classList.add("item");

            // Add new input fields for item code and quantity
            itemDiv.innerHTML = `
                <label for="itemCode">Item Code:</label>
                <input type="text" name="itemCode" onblur="fetchItemDetails(this)" required>

                <label for="quantity">Quantity:</label>
                <input type="number" name="quantity" min="1" oninput="updateBill(this)" required>

                <span class="item-name"></span>
                <span class="item-price"></span>
            `;

            container.appendChild(itemDiv);
        }

        // Function to fetch item details from the server based on the item code entered
        function fetchItemDetails(itemCodeInput) {
            const itemCode = itemCodeInput.value.trim();

            fetch(`/checkout?itemCode=${itemCode}`)
                .then(response => {
                    if (!response.ok) {
                        throw new Error('Network response was not ok');
                    }
                    return response.text(); // Read response as plain text
                })
                .then(data => {
                    const itemDiv = itemCodeInput.closest('.item');
                    const itemNameSpan = itemDiv.querySelector('.item-name');
                    const itemPriceSpan = itemDiv.querySelector('.item-price');

                    // Split the response data using the delimiter '|'
                    const responseParts = data.split('|');

                    if (responseParts[0] === 'success') {
                        // Display the retrieved item name and price
                        itemNameSpan.textContent = `Item: ${responseParts[1]}`;
                        itemPriceSpan.textContent = `Price: $${responseParts[2]}`;
                    } else {
                        // Handle invalid item code
                        itemNameSpan.textContent = 'Invalid Item Code';
                        itemPriceSpan.textContent = '';
                    }
                })
                .catch(error => {
                    console.error('Error fetching item details:', error);

                });
        }




        // Function to update the item name and price based on the item code entered
        function updateItemDetails(itemCodeInput) {
            const itemDiv = itemCodeInput.closest('.item');
            const itemCode = itemCodeInput.value.trim();
            const itemNameSpan = itemDiv.querySelector('.item-name');
            const itemPriceSpan = itemDiv.querySelector('.item-price');

            if (itemsData[itemCode]) {
                itemNameSpan.textContent = itemsData[itemCode].name;
                itemPriceSpan.textContent = `Price: $${itemsData[itemCode].price}`;
            } else {
                itemNameSpan.textContent = 'Invalid Item Code';
                itemPriceSpan.textContent = '';
            }
        }

        // Function to update the total bill dynamically
        function updateBill(quantityInput) {
            const itemDiv = quantityInput.closest('.item');
            const itemCodeInput = itemDiv.querySelector('input[name="itemCode"]');
            const itemCode = itemCodeInput.value.trim();
            const quantity = parseInt(quantityInput.value);

            if (itemsData[itemCode] && quantity) {
                const price = itemsData[itemCode].price;
                const itemTotal = price * quantity;

                // Update item price display
                const itemPriceSpan = itemDiv.querySelector('.item-price');
                itemPriceSpan.textContent = `Price: $${price} | Subtotal: $${itemTotal}`;

                // Calculate the total bill for all items
                calculateTotalBill();
            }
        }

        // Function to calculate the total bill
        function calculateTotalBill() {
            let currentTotal = 0;
            const itemDivs = document.querySelectorAll('#itemsContainer .item');

            itemDivs.forEach(itemDiv => {
                const itemCodeInput = itemDiv.querySelector('input[name="itemCode"]');
                const quantityInput = itemDiv.querySelector('input[name="quantity"]');
                const itemCode = itemCodeInput.value.trim();
                const quantity = parseInt(quantityInput.value);

                if (itemsData[itemCode] && quantity) {
                    currentTotal += itemsData[itemCode].price * quantity;
                }
            });

            // Update the total bill
            totalBill = currentTotal;
            document.getElementById('totalBill').textContent = `Total Bill: $${totalBill.toFixed(2)}`;
        }
    </script>
</head>
<body>
    <div class="container">
        <h1>Generate Bill</h1>
        <form action="checkout" method="post">
            <div id="itemsContainer">
                <div class="item">
                    <label for="itemCode">Item Code:</label>
                    <input type="text" name="itemCode"  required>

                    <label for="quantity">Quantity:</label>
                    <input type="number" name="quantity" min="1"  required>

                    <span class="item-name"></span>
                    <span class="item-price"></span>
                </div>
            </div>
            <button type="button" class="add-item-btn" onclick="addItemFields()">
                <i class="fas fa-plus"></i> Add Item
            </button>
            <div id="totalBill" class="message"><b>Total Amount:</b> Rs.0.00 /=</div></br></br>
            <label for="cashTendered">Cash Tendered:</label></br>
            <input type="number" step="0.01" name="cashTendered" class="cash-tendered" required min="0.01"></br>

            <label for="discountRate">Discount Rate (%):</label></br>
            <input type="number" step="0.1" name="discountRate" class="discount-rate" min="0" max="100"></br></br>

            <button type="submit">Checkout</button>
        </form>



    </div>
</body>
</html>
